package com.codelectro.taskmanager.service

import com.codelectro.taskmanager.dto.TaskRequest
import com.codelectro.taskmanager.dto.TaskResponse
import com.codelectro.taskmanager.dto.UserDto
import com.codelectro.taskmanager.dto.analytics.BoardColumnTaskCount
import com.codelectro.taskmanager.dto.board.BoardColumnResponse
import com.codelectro.taskmanager.dto.board.PriorityResponse
import com.codelectro.taskmanager.dto.project.ProjectBoardColumnConfigRequest
import com.codelectro.taskmanager.dto.project.ProjectRequest
import com.codelectro.taskmanager.dto.project.ProjectResponse
import com.codelectro.taskmanager.dto.project.TaskDetails
import com.codelectro.taskmanager.model.*
import java.time.LocalDateTime

fun User.toUserDto() = UserDto(id = id, username = username, email = email, imageURL = imageURL)

fun ProjectRequest.toProjectEntity(user: User) =
        Project(
                id = null,
                projectKey = projectKey,
                name = name,
                description = description,
                startDate = startDate,
                dueDate = dueDate,
                isCompleted = isCompleted,
                user = user
        )

fun Project.toProjectResponse(
        columnCounts: List<ColumnTaskCount>,
        boardColumnConfigs: List<ProjectBoardColumnConfigRequest>? = null
) =
        ProjectResponse(
                id = id,
                projectKey = projectKey,
                name = name,
                description = description,
                startDate = startDate,
                dueDate = dueDate,
                isCompleted = isCompleted,
                taskDetails = toTaskDetails(columnCounts),
                boardColumnConfigs = boardColumnConfigs
        )

fun toTaskDetails(columnCounts: List<ColumnTaskCount>) =
        TaskDetails(
                totalTasks = columnCounts.sumOf { it.getTaskCount() },
                columnCounts =
                        columnCounts.map {
                            BoardColumnTaskCount(
                                    boardColumnId = it.getBoardColumnId(),
                                    boardColumnKey = it.getBoardColumnKey(),
                                    boardColumnName = it.getBoardColumnName(),
                                    taskCount = it.getTaskCount(),
                                    color = it.getColor(),
                                    order = it.getColumnOrder()
                            )
                        }
        )

fun Project.toUpdate(projectRequest: ProjectRequest) =
        this.apply {
            name = projectRequest.name
            description = projectRequest.description
            isCompleted = projectRequest.isCompleted ?: isCompleted
            dueDate = projectRequest.dueDate
        }

fun TaskRequest.toTask(
        project: Project,
        user: User,
        assignee: User?,
        boardColumn: BoardColumn,
        priority: Priority
) =
        Task(
                title = title,
                description = description,
                priority = priority,
                boardColumn = boardColumn,
                startDate = startDate,
                completionDate = completionDate,
                issueType = issueType,
                dueDate = dueDate,
                project = project,
                user = user,
                assignee = assignee
        )

fun BoardColumn.toBoardColumnResponse() =
        BoardColumnResponse(
                id = id!!,
                key = key,
                name = name,
                description = description,
                color = color,
                order = columnOrder,
                isDefault = isDefault,
                isSystemDefault = isSystemDefault
        )

fun Priority.toPriorityResponse() =
        PriorityResponse(
                id = id!!,
                key = key,
                name = name,
                description = description,
                color = color,
                order = priorityOrder,
                icon = icon,
                isSystemDefault = isSystemDefault
        )

fun Task.toTaskResponseDto() =
        TaskResponse(
                id = id,
                taskKey = taskKey,
                title = title,
                description = description,
                boardColumn = boardColumn.toBoardColumnResponse(),
                priority = priority.toPriorityResponse(),
                issueType = issueType,
                completionDate = completionDate,
                dueDate = dueDate,
                startDate = startDate,
                updatedAt = updatedAt,
                createdAt = createdAt,
                assignee = assignee?.toUserDto(),
                reporter = user.toUserDto()
        )

fun Task.toUpdate(
        dto: TaskRequest,
        assignee: User?,
        boardColumn: BoardColumn?,
        priority: Priority?
) =
        this.apply {
            title = dto.title
            description = dto.description
            boardColumn?.let { this.boardColumn = it }
            priority?.let { this.priority = it }
            issueType = dto.issueType ?: this.issueType
            dueDate = dto.dueDate ?: this.dueDate
            updatedAt = LocalDateTime.now()
            completionDate = dto.completionDate ?: this.completionDate
            startDate = dto.startDate ?: this.startDate
            this.assignee = assignee
        }

fun ProjectBoardColumnConfig.toDto() =
        com.codelectro.taskmanager.dto.project.ProjectBoardColumnConfigRequest(
                boardColumnId = boardColumn.id!!,
                customName = customName,
                customColor = customColor,
                customOrder = customOrder,
                isExcluded = isExcluded,
                isDefault = boardColumn.isDefault
        )
