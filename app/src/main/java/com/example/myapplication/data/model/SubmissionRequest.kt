package com.example.myapplication.data.model

data class SubmissionRequest(
    val problemId: Long,
    val userId: Long,
    val userAnswer: String,
    val checkCount: Int,


    val studyTime: Int = 0
)