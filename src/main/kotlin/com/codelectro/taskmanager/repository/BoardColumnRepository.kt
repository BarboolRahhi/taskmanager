package com.codelectro.taskmanager.repository

import com.codelectro.taskmanager.model.BoardColumn
import org.springframework.data.jpa.repository.JpaRepository

interface BoardColumnRepository : JpaRepository<BoardColumn, Long> {
    fun findByIsSystemDefaultTrueOrderByColumnOrder(): List<BoardColumn>
    fun findByKey(key: String): BoardColumn?
    fun findByIsDefaultTrue(): BoardColumn?
}
