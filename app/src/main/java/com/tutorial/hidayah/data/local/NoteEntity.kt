package com.tutorial.hidayah.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "note_table")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true) @ColumnInfo(name = "id") val id: Long,
    @ColumnInfo(name = "title") val title: String,
    @ColumnInfo(name = "description") val description: String,
    @ColumnInfo(name = "date") val date: String,
    @ColumnInfo(name = "characters") val characters: Int
) {
    fun doesMatchSearchQuery(query: String): Boolean {
        return title.contains(query, ignoreCase = true)
                || description.contains(query, ignoreCase = true)
    }
}