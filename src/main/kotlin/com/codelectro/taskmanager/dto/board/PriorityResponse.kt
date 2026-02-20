package com.codelectro.taskmanager.dto.board

data class PriorityResponse(
    val id: Long,
    val key: String,
    val name: String,
    val description: String?,
    val color: String,
    val order: Int,
    val icon: String?,
    val isSystemDefault: Boolean
)
