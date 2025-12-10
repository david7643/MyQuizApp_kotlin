package com.example.myapplication.data

import android.content.Context


data class WrongProblem(
    val title: String,
    val question: String,
    val userAnswer: String,
    val correctAnswer: String
)
object StudyRepository {

    fun getWeeklyStudyCount(context: Context): List<Int> {
        return listOf(9, 12, 8, 15, 20, 7, 18)
    }

    fun getMonthlyStudyCount(context: Context): List<Int> {
        return listOf(
            2, 3, 4, 5, 7, 6, 8, 10, 12, 11,
            6, 4, 3, 5, 8, 12, 14, 13, 16, 19,
            13, 12, 10, 8, 6, 4, 5, 7, 8, 9
        )
    }
    fun getWrongProblems(context: Context): List<WrongProblem> {
        return listOf(
            WrongProblem(
                title = "자료구조 1번 문제",
                question = "스택의 특징은?",
                userAnswer = "FIFO",
                correctAnswer = "LIFO"
            ),
            WrongProblem(
                title = "네트워크 3번 문제",
                question = "HTTP 기본 포트는?",
                userAnswer = "21",
                correctAnswer = "80"
            )
        )
    }
}
