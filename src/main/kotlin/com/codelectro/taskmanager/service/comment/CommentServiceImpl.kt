package com.codelectro.taskmanager.service.comment

import com.codelectro.taskmanager.dto.CommentRequest
import com.codelectro.taskmanager.dto.CommentResponse
import com.codelectro.taskmanager.dto.UserDto
import com.codelectro.taskmanager.exception.NotFoundException
import com.codelectro.taskmanager.model.Comment
import com.codelectro.taskmanager.model.User
import com.codelectro.taskmanager.repository.CommentRepository
import com.codelectro.taskmanager.repository.TaskRepository
import com.codelectro.taskmanager.service.AuthService
import com.codelectro.taskmanager.repository.UserRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

import com.codelectro.taskmanager.service.toUserDto

@Service
class CommentServiceImpl(
    private val commentRepository: CommentRepository,
    private val taskRepository: TaskRepository,
    private val userRepository: UserRepository,
    private val authService: AuthService
) : CommentService {

    @Transactional
    override fun addComment(taskId: Long, request: CommentRequest): CommentResponse {
        val currentUserEmail = authService.getCurrentLoggedUser()
        val user = userRepository.findByEmail(currentUserEmail)
            ?: throw NotFoundException("User not found")

        val task = taskRepository.findById(taskId)
            .orElseThrow { NotFoundException("Task not found") }

        val comment = Comment(
            text = request.text,
            task = task,
            user = user
        )

        val savedComment = commentRepository.save(comment)
        return savedComment.toResponse()
    }

    @Transactional(readOnly = true)
    override fun getCommentsByTask(taskId: Long): List<CommentResponse> {
        if (!taskRepository.existsById(taskId)) {
            throw NotFoundException("Task not found")
        }
        return commentRepository.findByTaskId(taskId).map { it.toResponse() }
    }

    private fun Comment.toResponse(): CommentResponse {
        return CommentResponse(
            id = this.id!!,
            text = this.text,
            createdAt = this.createdAt,
            user = this.user.toUserDto()
        )
    }
}
