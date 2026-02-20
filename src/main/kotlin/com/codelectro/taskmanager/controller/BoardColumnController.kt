package com.codelectro.taskmanager.controller

import com.codelectro.taskmanager.dto.board.BoardColumnResponse
import com.codelectro.taskmanager.repository.BoardColumnRepository
import com.codelectro.taskmanager.service.toBoardColumnResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/board-columns")
class BoardColumnController(private val boardColumnRepository: BoardColumnRepository) {

    @GetMapping
    fun getAllBoardColumns(): ResponseEntity<List<BoardColumnResponse>> {
        val columns = boardColumnRepository.findByIsSystemDefaultTrueOrderByColumnOrder()
        val responseList = columns.map { it.toBoardColumnResponse() }
        return ResponseEntity.status(HttpStatus.OK).body(responseList)
    }
}
