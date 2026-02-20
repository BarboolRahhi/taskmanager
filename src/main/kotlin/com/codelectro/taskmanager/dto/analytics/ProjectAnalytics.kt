package com.codelectro.taskmanager.dto.analytics

data class ProjectAnalytics(
    val projectId: Long,
    val projectName: String,
    val totalTasks: Long,
    val columnCounts: List<BoardColumnTaskCount>
)
