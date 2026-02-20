package com.codelectro.taskmanager.dto.board

data class PriorityRequest(
    val name: String,
    val key: String,
    val description: String? = null,
    val color: String,
    val order: Int,
    val icon: String? = null
)
