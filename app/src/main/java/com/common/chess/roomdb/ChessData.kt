package com.common.chess.roomdb

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "notes")
data class ChessData(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    var desc: String,
    var date: Date,
    var color: Int
)