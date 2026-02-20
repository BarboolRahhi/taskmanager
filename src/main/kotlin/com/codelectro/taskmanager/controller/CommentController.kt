package com.codelectro.taskmanager.controller

import com.codelectro.taskmanager.dto.CommentRequest
import com.codelectro.taskmanager.dto.CommentResponse
import com.codelectro.taskmanager.service.comment.CommentService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import jakarta.validation.Valid

@RestController
@RequestMapping("/api/tasks/{taskId}/comments")
class CommentController(
    private val commentService: CommentService
) {

    @PostMapping
    fun addComment(
        @PathVariable taskId: Long,
        @Valid @RequestBody request: CommentRequest
    ): ResponseEntity<CommentResponse> {
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(commentService.addComment(taskId, request))
    }

    @GetMapping
    fun getComments(@PathVariable taskId: Long): ResponseEntity<List<CommentResponse>> {
        return ResponseEntity
            .status(HttpStatus.OK)
            .body(commentService.getCommentsByTask(taskId))
    }
}
