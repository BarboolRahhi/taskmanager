package com.codelectro.taskmanager.controller

import com.codelectro.taskmanager.dto.TaskRequest
import com.codelectro.taskmanager.dto.TaskResponse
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

    @GetMapping("/key/{taskKey}")
    fun getTaskByKey(@PathVariable taskKey: String): ResponseEntity<TaskResponse> {
        logger.info("TaskController: getTaskByKey request for taskKey: $taskKey")
        return ResponseEntity
            .status(HttpStatus.OK)
            .body(taskService.getTaskByKey(taskKey))
    }


    @GetMapping()
    fun getTasksWithPagination(
        @RequestParam(required = false) projectId: Long?,
        @RequestParam(required = false) boardColumnId: Long?,
        @RequestParam(required = false) priorityId: Long?,
        @RequestParam(required = false) query: String?,
        @RequestParam(defaultValue = "1") page: Int,
        @RequestParam(defaultValue = "10") size: Int,
        authentication: Authentication
    ) = ResponseEntity
        .status(HttpStatus.OK)
        .body(
            taskService
                .getTasksWithPagination(projectId, boardColumnId, priorityId, query, page, size, authentication.name)
        )

    @PutMapping("/{id}")
    fun updateTask(
        @RequestBody taskRequestDto: TaskRequest,
        @PathVariable id: Long
    ) = ResponseEntity
        .status(HttpStatus.OK)
        .body(taskService.updateTask(taskRequestDto, id))


    @DeleteMapping("/{id}")
    fun deleteTask(@RequestBody taskRequestDto: TaskRequest, @PathVariable id: Long) =
        ResponseEntity
            .status(HttpStatus.OK)
            .body(taskService.deleteTask(id))
}