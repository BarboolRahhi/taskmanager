package com.codelectro.taskmanager.service.project

import com.codelectro.taskmanager.dto.MessageResponse
import com.codelectro.taskmanager.dto.project.ProjectKeySuggestionResponse
import com.codelectro.taskmanager.dto.project.ProjectRequest
import com.codelectro.taskmanager.dto.project.ProjectResponse

interface ProjectService {
    fun createProject(projectRequest: ProjectRequest): ProjectResponse
    fun getProjectsByUser(email: String): List<ProjectResponse>
    fun deleteProject(id: Long): MessageResponse
    fun updateProject(projectDto: ProjectRequest, id: Long): ProjectResponse
    fun suggestProjectKey(projectName: String): ProjectKeySuggestionResponse
    fun getProjectByKey(key: String): ProjectResponse
    fun updateProjectColumns(
            id: Long,
            columnConfigs:
                    List<com.codelectro.taskmanager.dto.project.ProjectBoardColumnConfigRequest>
    ): ProjectResponse
}
