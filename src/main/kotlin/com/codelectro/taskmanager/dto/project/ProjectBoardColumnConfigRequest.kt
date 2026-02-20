package com.codelectro.taskmanager.dto.project

import com.fasterxml.jackson.annotation.JsonProperty

data class ProjectBoardColumnConfigRequest(
        val boardColumnId: Long? = null,
        val customName: String? = null,
        val customColor: String? = null,
        val customOrder: Int? = null,
        @JsonProperty("excluded") val isExcluded: Boolean = false,
        @JsonProperty("default") val isDefault: Boolean? = null
)
