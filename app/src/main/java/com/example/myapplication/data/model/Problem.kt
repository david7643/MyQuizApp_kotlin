package com.example.myapplication.data.model

import java.util.Date

data class Problem(
    val problemId: Long,
    val question: String,
    val answer: String,

    val problemLevel: Int?,
    val nextReviewTime: Date?,

    val totalAttempts: Int? = 0,
    val isScrapped: Boolean = false

    )

