package com.codelectro.taskmanager.repository

import com.codelectro.taskmanager.model.ProjectBoardColumnConfig
import org.springframework.data.jpa.repository.JpaRepository

interface ProjectBoardColumnConfigRepository : JpaRepository<ProjectBoardColumnConfig, Long> {
    fun findByProjectId(projectId: Long): List<ProjectBoardColumnConfig>
    fun findByProjectIdAndBoardColumnId(projectId: Long, boardColumnId: Long): ProjectBoardColumnConfig?
    fun findByProjectIdAndIsExcludedFalse(projectId: Long): List<ProjectBoardColumnConfig>
}
