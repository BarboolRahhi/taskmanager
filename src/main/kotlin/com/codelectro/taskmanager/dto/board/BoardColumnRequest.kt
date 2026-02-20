package com.codelectro.taskmanager.dto.board

data class BoardColumnRequest(
    val name: String,
    val key: String,
    val description: String? = null,
    val color: String,
    val order: Int
)
