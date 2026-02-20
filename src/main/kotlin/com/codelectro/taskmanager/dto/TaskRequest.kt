package com.codelectro.taskmanager.dto

import jakarta.validation.constraints.NotNull
import java.time.LocalDate

data class TaskRequest(
    var title: String,
    var description: String,
    var boardColumnId: Long?,
    var issueType: String?,
    var priorityId: Long?,
    val dueDate: LocalDate?,
    val startDate: LocalDate?,
    var completionDate: LocalDate?,
    @field:NotNull var projectId: Long?,
    var assigneeId: Long?
)