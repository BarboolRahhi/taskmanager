package com.codelectro.taskmanager.service.task

import com.codelectro.taskmanager.dto.MessageResponse
import com.codelectro.taskmanager.dto.PagingResponseDto
import com.codelectro.taskmanager.dto.TaskRequest
import com.codelectro.taskmanager.dto.TaskResponse
import com.codelectro.taskmanager.exception.NotFoundException
import com.codelectro.taskmanager.exception.UnauthorizedException
import com.codelectro.taskmanager.model.*
import com.codelectro.taskmanager.repository.*
import com.codelectro.taskmanager.service.AuthService
import com.codelectro.taskmanager.service.toTask
import com.codelectro.taskmanager.service.toTaskResponseDto
import com.codelectro.taskmanager.service.toUpdate
import jakarta.transaction.Transactional
import java.time.LocalDateTime
import org.springframework.dao.DataIntegrityViolationException
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.data.jpa.domain.Specification
import org.springframework.resilience.annotation.Retryable
import org.springframework.stereotype.Service

@Service
class TaskServiceImpl(
        private val taskRepository: TaskRepository,
        private val projectRepository: ProjectRepository,
        private val userRepository: UserRepository,
        private val boardColumnRepository: BoardColumnRepository,
        private val priorityRepository: PriorityRepository,
        private val authService: AuthService
) : TaskService {

    companion object {
        const val PRIORITY = "priority"
        const val BOARD_COLUMN = "boardColumn"
        const val USER = "user"
        const val EMAIL = "email"
        const val TITLE = "title"
        const val DESCRIPTION = "description"
        const val PROJECT = "project"
        const val ID = "id"
    }

    @Transactional
    @Retryable(
            includes = [DataIntegrityViolationException::class],
            maxRetries = 3,
            delay = 50,
            jitter = 10
    )
    override fun createTask(taskRequestDto: TaskRequest): TaskResponse {
        val currentUserEmail = authService.getCurrentLoggedUser()
        val user =
                userRepository.findByEmail(currentUserEmail)
                        ?: throw NotFoundException("User Not Found!")

        val project =
                projectRepository.findById(taskRequestDto.projectId!!).orElseThrow {
                    throw NotFoundException("Category Not Found")
                }

        if (project.user.email != currentUserEmail) {
            throw UnauthorizedException("Access is denied due to invalid credentials!")
        }

        val assignee =
                taskRequestDto.assigneeId?.let {
                    userRepository.findById(it).orElseThrow {
                        NotFoundException("Assignee not found")
                    }
                }

        // Get board column and priority entities
        val boardColumn =
                taskRequestDto.boardColumnId?.let {
                    boardColumnRepository.findById(it).orElseThrow {
                        NotFoundException("Board column not found")
                    }
                }
                        ?: boardColumnRepository.findByIsDefaultTrue()
                                ?: throw NotFoundException("Default board column not found")

        val priority =
                taskRequestDto.priorityId?.let {
                    priorityRepository.findById(it).orElseThrow {
                        NotFoundException("Priority not found")
                    }
                }
                        ?: priorityRepository.findByKey("MEDIUM")
                                ?: throw NotFoundException("Default priority not found")

        // Generate task key and sequence
        // Spring Framework 6 @Retryable will automatically retry on DataIntegrityViolationException
        // which occurs when concurrent users create tasks with the same sequence number
        val task = taskRequestDto.toTask(project, user, assignee, boardColumn, priority)
        val nextSequence = taskRepository.findMaxTaskSequenceByProjectId(project.id!!) + 1
        task.taskSequence = nextSequence
        task.taskKey = "${project.projectKey}-$nextSequence"

        return taskRepository.save(task).toTaskResponseDto()
    }

    override fun getTaskByKey(taskKey: String): TaskResponse {
        val task =
                taskRepository.findByTaskKey(taskKey)
                        ?: throw NotFoundException("Task with key '$taskKey' not found")
        return task.toTaskResponseDto()
    }

    override fun getTasksWithPagination(
            projectId: Long?,
            boardColumnId: Long?,
            priorityId: Long?,
            query: String?,
            page: Int,
            size: Int,
            email: String
    ): PagingResponseDto<TaskResponse> {
        val pageable = PageRequest.of(page - 1, size)
        return getPagingDto(
                taskRepository.findAll(
                        getSpecification(projectId, boardColumnId, priorityId, query, email),
                        pageable
                )
        )
    }

    fun getSpecification(
            projectId: Long?,
            boardColumnId: Long?,
            priorityId: Long?,
            query: String?,
            email: String
    ): Specification<Task> {
        return Specification<Task> { root, cq, cb ->
            root.fetch<Task, Project>("project")
            root.fetch<Task, BoardColumn>("boardColumn")
            root.fetch<Task, Priority>("priority")

            var predicate = cb.conjunction()

            projectId?.let {
                predicate =
                        cb.and(
                                predicate,
                                cb.equal(root.get<Project>(PROJECT).get<Int>(ID), projectId)
                        )
            }

            query?.let {
                predicate =
                        cb.and(
                                predicate,
                                cb.like(
                                        cb.concat(root.get(TITLE), root.get(DESCRIPTION)),
                                        "%$query%"
                                )
                        )
            }
            boardColumnId?.let {
                predicate =
                        cb.and(
                                predicate,
                                cb.equal(
                                        root.get<BoardColumn>(BOARD_COLUMN).get<Long>(ID),
                                        boardColumnId
                                )
                        )
            }
            priorityId?.let {
                predicate =
                        cb.and(
                                predicate,
                                cb.equal(root.get<Priority>(PRIORITY).get<Long>(ID), priorityId)
                        )
            }
            cq.orderBy(cb.desc(root.get<LocalDateTime>("createdAt")))
            return@Specification predicate
        }
    }

    private fun getPagingDto(pageTask: Page<Task>): PagingResponseDto<TaskResponse> {
        val taskDto = pageTask.content.map { task -> task.toTaskResponseDto() }
        return PagingResponseDto(
                data = taskDto,
                totalItems = pageTask.totalElements,
                totalPages = pageTask.totalPages,
                currentPage = pageTask.number + 1
        )
    }

    override fun deleteTask(id: Long): MessageResponse {
        val task =
                taskRepository.findById(id).orElseThrow {
                    throw NotFoundException("Task not Found!")
                }

        val currentUserEmail = authService.getCurrentLoggedUser()
        if (task.user.email != currentUserEmail) {
            throw UnauthorizedException("Access is denied due to invalid credentials")
        }
        taskRepository.delete(task)
        return MessageResponse("Task Deleted!")
    }

    override fun updateTask(taskRequestDto: TaskRequest, id: Long): TaskResponse {
        val task =
                taskRepository.findById(id).orElseThrow {
                    throw NotFoundException("Task not Found!")
                }

        val currentUserEmail = authService.getCurrentLoggedUser()

        if (task.user.email != currentUserEmail) {
            throw UnauthorizedException("Access is denied due to invalid credentials")
        }

        val assignee =
                taskRequestDto.assigneeId?.let {
                    userRepository.findById(it).orElseThrow {
                        NotFoundException("Assignee not found")
                    }
                }

        val boardColumn =
                taskRequestDto.boardColumnId?.let {
                    boardColumnRepository.findById(it).orElseThrow {
                        NotFoundException("Board column not found")
                    }
                }

        val priority =
                taskRequestDto.priorityId?.let {
                    priorityRepository.findById(it).orElseThrow {
                        NotFoundException("Priority not found")
                    }
                }

        return taskRepository
                .save(task.toUpdate(taskRequestDto, assignee, boardColumn, priority))
                .toTaskResponseDto()
    }
}
