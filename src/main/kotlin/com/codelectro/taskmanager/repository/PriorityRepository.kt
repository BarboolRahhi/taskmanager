package com.codelectro.taskmanager.repository

import com.codelectro.taskmanager.model.Priority
import org.springframework.data.jpa.repository.JpaRepository

interface PriorityRepository : JpaRepository<Priority, Long> {
    fun findAllByOrderByPriorityOrder(): List<Priority>
    fun findByKey(key: String): Priority?
}
