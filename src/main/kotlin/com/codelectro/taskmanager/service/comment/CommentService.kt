package com.codelectro.taskmanager.service.comment

import com.codelectro.taskmanager.dto.CommentRequest
import com.codelectro.taskmanager.dto.CommentResponse

interface CommentService {
    fun addComment(taskId: Long, request: CommentRequest): CommentResponse
    fun getCommentsByTask(taskId: Long): List<CommentResponse>
}
