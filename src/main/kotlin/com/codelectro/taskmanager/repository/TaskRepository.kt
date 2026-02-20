package com.codelectro.taskmanager.repository

import com.codelectro.taskmanager.model.ColumnTaskCount
import com.codelectro.taskmanager.model.Task
import com.codelectro.taskmanager.model.TaskStatus
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.JpaSpecificationExecutor
import org.springframework.data.jpa.repository.Modifying
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param

interface TaskRepository : JpaRepository<Task, Long>, JpaSpecificationExecutor<Task> {
    fun findByUserEmail(email: String, pageable: Pageable): Page<Task>

    @Query(
            """
       SELECT t.project.id as projectId,
       COUNT(*) as totalTask,
       COUNT(CASE WHEN t.boardColumn.key = 'TODO' THEN 1 END) as countOfTodoTask,
       COUNT(CASE WHEN t.boardColumn.key = 'IN_PROGRESS' THEN 1 END) as countOfInProgressTask,
       COUNT(CASE WHEN t.boardColumn.key = 'DONE' THEN 1 END) as countOfDoneTask
       FROM Task t 
       WHERE t.user.email = :email 
       GROUP BY t.project.id
    """
    )
    fun getStatusOfTaskByUser(@Param("email") email: String): List<TaskStatus>

    @Modifying
    @Query("delete from Task t where t.project.id = :projectId")
    fun deleteByProjectId(@Param("projectId") projectId: Long)

    @Query("SELECT COALESCE(MAX(t.taskSequence), 0) FROM Task t WHERE t.project.id = :projectId")
    fun findMaxTaskSequenceByProjectId(@Param("projectId") projectId: Long): Long

    fun findByTaskKey(taskKey: String): Task?

    /**
     * Get task counts grouped by board column for a specific project. Respects project-specific
     * column exclusions and customizations.
     */
    @Query(
            """
        SELECT 
            bc.id as boardColumnId,
            bc.key as boardColumnKey,
            COALESCE(pbcc.customName, bc.name) as boardColumnName,
            COUNT(t.id) as taskCount,
            COALESCE(pbcc.customColor, bc.color) as color,
            COALESCE(pbcc.customOrder, bc.columnOrder) as columnOrder
        FROM BoardColumn bc
        LEFT JOIN ProjectBoardColumnConfig pbcc 
            ON pbcc.boardColumn.id = bc.id 
            AND pbcc.project.id = :projectId
        LEFT JOIN Task t 
            ON t.boardColumn.id = bc.id 
            AND t.project.id = :projectId
        WHERE (bc.isSystemDefault = true OR pbcc.id IS NOT NULL)
            AND (pbcc.id IS NULL OR pbcc.isExcluded = false)
        GROUP BY bc.id, bc.key, bc.name, bc.color, bc.columnOrder, 
                 pbcc.customName, pbcc.customColor, pbcc.customOrder
        ORDER BY COALESCE(pbcc.customOrder, bc.columnOrder)
    """
    )
    fun getColumnTaskCountsByProject(@Param("projectId") projectId: Long): List<ColumnTaskCount>
}
