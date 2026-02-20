package com.codelectro.taskmanager.dto.analytics

data class BoardColumnTaskCount(
    val boardColumnId: Long,
    val boardColumnKey: String,
    val boardColumnName: String,
    val taskCount: Long,
    val color: String?,
    val order: Int
)
