package com.codelectro.taskmanager.model

interface ColumnTaskCount {
    fun getBoardColumnId(): Long
    fun getBoardColumnKey(): String
    fun getBoardColumnName(): String
    fun getTaskCount(): Long
    fun getColor(): String?
    fun getColumnOrder(): Int
}
