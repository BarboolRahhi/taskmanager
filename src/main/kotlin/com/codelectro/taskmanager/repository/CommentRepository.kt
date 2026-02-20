package com.codelectro.taskmanager.repository

import com.codelectro.taskmanager.model.Comment
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface CommentRepository : JpaRepository<Comment, Long> {
    fun findByTaskId(taskId: Long): List<Comment>
}
