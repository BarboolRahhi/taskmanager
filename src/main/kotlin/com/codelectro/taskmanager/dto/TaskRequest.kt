package com.codelectro.taskmanager.dto

import com.codelectro.taskmanager.model.Priority
import com.codelectro.taskmanager.model.Status
import jakarta.validation.constraints.NotNull

data class TaskRequest(
        var title: String,
        var description: String,
        var status: Status?,
        var priority: Priority,
        @field:NotNull var projectId: Int?
)