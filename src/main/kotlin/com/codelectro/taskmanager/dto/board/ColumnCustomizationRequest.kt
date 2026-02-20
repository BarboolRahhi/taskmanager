package com.codelectro.taskmanager.dto.board

data class ColumnCustomizationRequest(
    val customName: String? = null,
    val customColor: String? = null,
    val customOrder: Int? = null
)
