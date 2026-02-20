package com.codelectro.taskmanager.repository

import com.codelectro.taskmanager.model.ProjectPriorityConfig
import org.springframework.data.jpa.repository.JpaRepository

interface ProjectPriorityConfigRepository : JpaRepository<ProjectPriorityConfig, Long> {
    fun findByProjectId(projectId: Long): List<ProjectPriorityConfig>
    fun findByProjectIdAndPriorityId(projectId: Long, priorityId: Long): ProjectPriorityConfig?
    fun findByProjectIdAndIsExcludedFalse(projectId: Long): List<ProjectPriorityConfig>
}
