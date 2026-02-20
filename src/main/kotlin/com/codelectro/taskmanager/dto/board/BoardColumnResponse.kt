package com.codelectro.taskmanager.dto.board

data class BoardColumnResponse(
    val id: Long,
    val key: String,
    val name: String,
    val description: String?,
    val color: String,
    val order: Int,
    val isDefault: Boolean,
    val isSystemDefault: Boolean
)
