package com.example.praktam3.model

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList

data class PostData(
    val author: String,
    val content: String,
    val time: String,
    val replies: SnapshotStateList<ReplyData> = mutableStateListOf()
)

data class ReplyData(val author: String, val content: String, val time: String)
