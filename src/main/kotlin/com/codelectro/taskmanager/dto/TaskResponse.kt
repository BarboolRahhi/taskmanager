package com.codelectro.taskmanager.dto

import com.codelectro.taskmanager.dto.board.BoardColumnResponse
import com.codelectro.taskmanager.dto.board.PriorityResponse
import com.fasterxml.jackson.annotation.JsonFormat
import java.time.LocalDate
import java.time.LocalDateTime

data class TaskResponse(
        var id: Long?,
        var taskKey: String,
        var title: String,
        var description: String,
        var boardColumn: BoardColumnResponse,
        var priority: PriorityResponse,
        var issueType: String?,
        @JsonFormat(pattern = "EEE, d MMM yyyy")
        var createdAt: LocalDateTime,
        var updatedAt: LocalDateTime,
        val startDate: LocalDate?,
        val dueDate: LocalDate?,
        var completionDate: LocalDate?,
        var assignee: UserDto?,
        var reporter: UserDto?
)