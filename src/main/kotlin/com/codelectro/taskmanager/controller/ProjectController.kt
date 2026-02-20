package com.codelectro.taskmanager.controller

import com.codelectro.taskmanager.dto.project.ProjectKeySuggestionResponse
import com.codelectro.taskmanager.dto.project.ProjectRequest
import com.codelectro.taskmanager.repository.TaskRepository
import com.codelectro.taskmanager.service.project.ProjectService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.core.Authentication
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/project")
class ProjectController(
        private val projectService: ProjectService,
        private val taskRepository: TaskRepository
) {

        @PostMapping
        fun createProject(@RequestBody projectDto: ProjectRequest) =
                ResponseEntity.status(HttpStatus.OK).body(projectService.createProject(projectDto))

        @GetMapping
        fun getAllProjects(authentication: Authentication) =
                ResponseEntity.status(HttpStatus.OK)
                        .body(projectService.getProjectsByUser(authentication.name))

        @GetMapping("/{key}")
        fun getProjectByKey(@PathVariable key: String) =
                ResponseEntity.status(HttpStatus.OK).body(projectService.getProjectByKey(key))

        @GetMapping("/test")
        fun getAllProjects1(authentication: Authentication) =
                ResponseEntity.status(HttpStatus.OK)
                        .body(taskRepository.getStatusOfTaskByUser(authentication.name))

        @PutMapping("/{id}")
        fun updateProject(@RequestBody projectDto: ProjectRequest, @PathVariable id: Long) =
                ResponseEntity.status(HttpStatus.OK)
                        .body(projectService.updateProject(projectDto, id))

        @PutMapping("/{id}/columns")
        fun updateProjectColumns(
                @PathVariable id: Long,
                @RequestBody
                columnConfigs:
                        List<com.codelectro.taskmanager.dto.project.ProjectBoardColumnConfigRequest>
        ) =
                ResponseEntity.status(HttpStatus.OK)
                        .body(projectService.updateProjectColumns(id, columnConfigs))

        @DeleteMapping("/{id}")
        fun deleteProject(@PathVariable id: Long) =
                ResponseEntity.status(HttpStatus.OK).body(projectService.deleteProject(id))

        @GetMapping("/suggest-key")
        fun suggestProjectKey(
                @RequestParam name: String
        ): ResponseEntity<ProjectKeySuggestionResponse> =
                ResponseEntity.status(HttpStatus.OK).body(projectService.suggestProjectKey(name))
}
