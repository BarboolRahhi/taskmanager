package com.codelectro.taskmanager.dto

import jakarta.validation.constraints.NotBlank

data class CommentRequest(
    @field:NotBlank
    val text: String
)
