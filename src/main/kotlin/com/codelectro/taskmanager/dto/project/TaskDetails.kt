package com.codelectro.taskmanager.dto.project

import com.codelectro.taskmanager.dto.analytics.BoardColumnTaskCount

data class TaskDetails(
    var totalTasks: Long,
    var columnCounts: List<BoardColumnTaskCount>
)