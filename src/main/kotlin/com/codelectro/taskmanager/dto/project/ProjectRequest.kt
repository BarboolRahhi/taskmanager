package com.codelectro.taskmanager.dto.project

import java.time.LocalDate
import org.springframework.format.annotation.DateTimeFormat

data class ProjectRequest(
        var projectKey: String,
        var name: String,
        var description: String,
        @DateTimeFormat(pattern = "yyyy-MM-dd") var startDate: LocalDate,
        @DateTimeFormat(pattern = "yyyy-MM-dd") var dueDate: LocalDate?,
        var isCompleted: Boolean? = false
)
