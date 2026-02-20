package com.codelectro.taskmanager.service.project

import com.codelectro.taskmanager.dto.MessageResponse
import com.codelectro.taskmanager.dto.project.ProjectKeySuggestionResponse
import com.codelectro.taskmanager.dto.project.ProjectRequest
import com.codelectro.taskmanager.dto.project.ProjectResponse
import com.codelectro.taskmanager.exception.NotFoundException
import com.codelectro.taskmanager.exception.UnauthorizedException
import com.codelectro.taskmanager.model.ProjectBoardColumnConfig
import com.codelectro.taskmanager.repository.BoardColumnRepository
import com.codelectro.taskmanager.repository.ProjectBoardColumnConfigRepository
import com.codelectro.taskmanager.repository.ProjectRepository
import com.codelectro.taskmanager.repository.TaskRepository
import com.codelectro.taskmanager.repository.UserRepository
import com.codelectro.taskmanager.service.AuthService
import com.codelectro.taskmanager.service.toDto
import com.codelectro.taskmanager.service.toProjectEntity
import com.codelectro.taskmanager.service.toProjectResponse
import com.codelectro.taskmanager.service.toUpdate
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ProjectServiceImpl(
        private val projectRepository: ProjectRepository,
        private val taskRepository: TaskRepository,
        private val userRepository: UserRepository,
        private val authService: AuthService,
        private val boardColumnRepository: BoardColumnRepository,
        private val projectBoardColumnConfigRepository: ProjectBoardColumnConfigRepository
) : ProjectService {

    @Transactional
    override fun createProject(projectRequest: ProjectRequest): ProjectResponse {
        val currentUserEmail = authService.getCurrentLoggedUser()

        val user =
                userRepository.findByEmail(currentUserEmail)
                        ?: throw NotFoundException("User Not Found!")
        val savedProject = projectRepository.save(projectRequest.toProjectEntity(user))

        return savedProject.toProjectResponse(emptyList(), emptyList())
    }

    @Transactional(readOnly = true)
    override fun getProjectsByUser(email: String): List<ProjectResponse> {
        val userProjects = projectRepository.findByUserEmail(email)

        return userProjects.map { project ->
            val columnCounts = taskRepository.getColumnTaskCountsByProject(project.id!!)
            val configs =
                    projectBoardColumnConfigRepository.findByProjectId(project.id!!).map {
                        it.toDto()
                    }
            project.toProjectResponse(columnCounts, configs)
        }
    }

    @Transactional
    override fun deleteProject(id: Long): MessageResponse {
        val project =
                projectRepository.findById(id).orElseThrow {
                    throw NotFoundException("Category Not Found")
                }
        val currentUserEmail = authService.getCurrentLoggedUser()

        if (project.user.email != currentUserEmail) {
            throw UnauthorizedException("User Not allowed to Delete!")
        }
        taskRepository.deleteByProjectId(project.id!!)
        projectRepository.delete(project)
        return MessageResponse("Project Deleted!")
    }

    @Transactional
    override fun updateProject(projectDto: ProjectRequest, id: Long): ProjectResponse {

        val project =
                projectRepository.findById(id).orElseThrow {
                    throw NotFoundException("Category Not Found")
                }

        val currentUserEmail = authService.getCurrentLoggedUser()

        if (project.user.email != currentUserEmail) {
            throw UnauthorizedException("User Not allowed to Update!")
        }

        val updatedProject = projectRepository.save(project.toUpdate(projectDto))

        val finalConfigs =
                projectBoardColumnConfigRepository.findByProjectId(updatedProject.id!!).map {
                    it.toDto()
                }
        return updatedProject.toProjectResponse(emptyList(), finalConfigs)
    }

    @Transactional
    override fun updateProjectColumns(
            id: Long,
            columnConfigs:
                    List<com.codelectro.taskmanager.dto.project.ProjectBoardColumnConfigRequest>
    ): ProjectResponse {
        val project =
                projectRepository.findById(id).orElseThrow {
                    throw NotFoundException("Project Not Found")
                }

        val currentUserEmail = authService.getCurrentLoggedUser()

        if (project.user.email != currentUserEmail) {
            throw UnauthorizedException("User Not allowed to Update!")
        }

        // Update board column configurations
        val requestedIds = mutableListOf<Long>()

        columnConfigs.forEach { configReq ->
            val boardColumn: com.codelectro.taskmanager.model.BoardColumn? =
                    if (configReq.boardColumnId != null) {
                        boardColumnRepository.findById(configReq.boardColumnId).orElse(null)
                    } else {
                        // Create new custom BoardColumn
                        val newCol =
                                com.codelectro.taskmanager.model.BoardColumn(
                                        key =
                                                "COL_" +
                                                        java.util
                                                                .UUID
                                                                .randomUUID()
                                                                .toString()
                                                                .substring(0, 8)
                                                                .uppercase(),
                                        name = configReq.customName ?: "New Column",
                                        color = configReq.customColor ?: "#6c757d",
                                        columnOrder = configReq.customOrder ?: 0,
                                        isDefault = false,
                                        isSystemDefault = false
                                )
                        boardColumnRepository.save(newCol)
                    }

            if (boardColumn != null) {
                requestedIds.add(boardColumn.id!!)
                // Check if config already exists for this project and column
                var existingConfig =
                        projectBoardColumnConfigRepository.findByProjectIdAndBoardColumnId(
                                project.id!!,
                                boardColumn.id!!
                        )

                if (existingConfig != null) {
                    existingConfig.customName = configReq.customName
                    existingConfig.customColor = configReq.customColor
                    existingConfig.customOrder = configReq.customOrder
                    existingConfig.isExcluded = configReq.isExcluded
                } else {
                    existingConfig =
                            ProjectBoardColumnConfig(
                                    project = project,
                                    boardColumn = boardColumn,
                                    customName = configReq.customName,
                                    customColor = configReq.customColor,
                                    customOrder = configReq.customOrder,
                                    isExcluded = configReq.isExcluded
                            )
                }
                projectBoardColumnConfigRepository.save(existingConfig)
            }
        }

        // Delete omitted custom and non-default columns
        val existingConfigs = projectBoardColumnConfigRepository.findByProjectId(project.id!!)
        existingConfigs.forEach { config ->
            if (!requestedIds.contains(config.boardColumn.id) && !config.boardColumn.isDefault) {
                projectBoardColumnConfigRepository.delete(config)
            }
        }

        val finalConfigs =
                projectBoardColumnConfigRepository.findByProjectId(project.id!!).map { it.toDto() }
        return project.toProjectResponse(emptyList(), finalConfigs)
    }

    override fun suggestProjectKey(projectName: String): ProjectKeySuggestionResponse {
        // Logic to generate short key
        val words = projectName.trim().split("\\s+".toRegex())
        var key =
                if (words.size == 1) {
                    if (projectName.length < 4) projectName.uppercase()
                    else projectName.substring(0, 4).uppercase()
                } else {
                    words.take(4).joinToString("") { it.take(1) }.uppercase()
                }

        key = key.filter { it.isLetterOrDigit() }

        if (key.length < 2) {
            key = projectName.take(2).uppercase().filter { it.isLetterOrDigit() }
        }

        if (key.isEmpty()) {
            key = "PRJ"
        }

        // Check for uniqueness and append number if needed
        val currentUserEmail = authService.getCurrentLoggedUser()
        var uniqueKey = key
        var counter = 1
        while (projectRepository.existsByProjectKeyAndUserEmail(uniqueKey, currentUserEmail)) {
            uniqueKey = "$key$counter"
            counter++
        }

        return ProjectKeySuggestionResponse(uniqueKey, projectName)
    }

    @Transactional(readOnly = true)
    override fun getProjectByKey(key: String): ProjectResponse {
        val currentUserEmail = authService.getCurrentLoggedUser()
        val project =
                projectRepository.findByProjectKeyAndUserEmail(key, currentUserEmail).orElseThrow {
                    NotFoundException("Project Not Found with key: $key")
                }

        val columnCounts = taskRepository.getColumnTaskCountsByProject(project.id!!)
        val configs =
                projectBoardColumnConfigRepository.findByProjectId(project.id!!).map { it.toDto() }
        return project.toProjectResponse(columnCounts, configs)
    }
}
