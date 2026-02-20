package com.codelectro.taskmanager.service.task

import com.codelectro.taskmanager.dto.MessageResponse
import com.codelectro.taskmanager.dto.PagingResponseDto
import com.codelectro.taskmanager.dto.TaskRequest
import com.codelectro.taskmanager.dto.TaskResponse

interface TaskService {
    fun createTask(taskRequestDto: TaskRequest): TaskResponse
    fun getTaskByKey(taskKey: String): TaskResponse
    fun getTasksWithPagination(
        projectId: Long?,
        boardColumnId: Long?,
        priorityId: Long?,
        query: String?,
        page: Int,
        size: Int,
        email: String
    ): PagingResponseDto<TaskResponse>
    fun deleteTask(id: Long): MessageResponse
    fun updateTask(taskRequestDto: TaskRequest, id: Long): TaskResponse
}