package com.example.myapplication.ui.home

data class QuestItem(
    val title: String,
    val current: Int,
    val goal: Int,
    val unit: String,
    val isCompleted: Boolean
)