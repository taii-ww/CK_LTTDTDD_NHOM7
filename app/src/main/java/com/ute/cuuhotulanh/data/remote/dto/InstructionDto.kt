package com.ute.cuuhotulanh.data.remote.dto

/** Một nhóm hướng dẫn nấu (analyzedInstructions). Thường chỉ có 1 nhóm. */
data class InstructionDto(
    val name: String? = null,
    val steps: List<StepDto>? = null
)

/** Một bước nấu. */
data class StepDto(
    val number: Int = 0,
    val step: String? = null
)
