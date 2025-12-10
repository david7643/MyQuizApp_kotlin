package com.example.myapplication.ui.home

data class CourseItem(
    val title: String,
    val progressPercent: Int,
    val solvedCount: Int = 0,
    val goal: Int = 60
)