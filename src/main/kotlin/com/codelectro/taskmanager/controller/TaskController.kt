package com.codelectro.taskmanager.controller

import com.codelectro.taskmanager.dto.TaskRequest
import com.codelectro.taskmanager.dto.TaskResponse
import com.codelectro.taskmanager.model.Priority
import com.codelectro.taskmanager.model.Status
import com.codelectro.taskmanager.repository.TaskRepository
import com.codelectro.taskmanager.service.task.TaskService
import jakarta.validation.Valid
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.core.Authentication
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/tasks")
//@Validated
class TaskController(
    private val taskService: TaskService,
    private val taskRepository: TaskRepository
) {

    private val logger = LoggerFactory.getLogger(TaskController::class.java)

    @PostMapping
    fun createTask(@Valid @RequestBody taskRequestDto: TaskRequest): ResponseEntity<TaskResponse> {
        logger.info("TaskController: createTask request payload $taskRequestDto")
        return ResponseEntity
            .status(HttpStatus.OK)
            .body(taskService.createTask(taskRequestDto))
    }


    @GetMapping()
    fun getTasksWithPagination(
        @RequestParam(required = false) projectId: Int?,
        @RequestParam(required = false) status: Status?,
        @RequestParam(required = false) priority: Priority?,
        @RequestParam(required = false) query: String?,
        @RequestParam(defaultValue = "1") page: Int,
        @RequestParam(defaultValue = "10") size: Int,
        authentication: Authentication
    ) = ResponseEntity
        .status(HttpStatus.OK)
        .body(
            taskService
                .getTasksWithPagination(projectId, status, priority, query, page, size, authentication.name)
        )

    @PutMapping("/{id}")
    fun updateTask(
        @RequestBody taskRequestDto: TaskRequest,
        @PathVariable id: Int
    ) = ResponseEntity
        .status(HttpStatus.OK)
        .body(taskService.updateTask(taskRequestDto, id))


    @DeleteMapping("/{id}")
    fun deleteTask(@RequestBody taskRequestDto: TaskRequest, @PathVariable id: Int) =
        ResponseEntity
            .status(HttpStatus.OK)
            .body(taskService.deleteTask(id))
}