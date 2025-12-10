package com.example.myapplication.util

import com.example.myapplication.R

object CharacterManager {

    const val TYPE_DEFAULT = 0
    const val TYPE_CONFUSED = 1
    const val TYPE_CORRECT = 2
    const val TYPE_WRONG = 3

    private val PENGUIN_SET = listOf(
        R.drawable.quit,
        R.drawable.quit2,
        R.drawable.quit3,
        R.drawable.quit4
    )

    private val RABBIT_SET = listOf(
        R.drawable.quit_rabbit,
        R.drawable.quit_rabbit2,
        R.drawable.quit_rabbit3,
        R.drawable.quit_rabbit4
    )
    private val PANDA_SET = listOf(
        R.drawable.quit_panda,
        R.drawable.quit_panda2,
        R.drawable.quit_panda3,
        R.drawable.quit_panda4,
    )

    val SKINS = listOf(PENGUIN_SET, RABBIT_SET, PANDA_SET)


    fun getImageRes(skinIndex: Int, type: Int): Int {
        val safeSkinIndex = if (skinIndex in SKINS.indices) skinIndex else 0
        val selectedSet = SKINS[safeSkinIndex]
        
        val safeType = if (type in selectedSet.indices) type else 0
        
        return selectedSet[safeType]
    }
    
    fun getPreviewImage(skinIndex: Int): Int {
        return getImageRes(skinIndex, TYPE_DEFAULT)
    }
}