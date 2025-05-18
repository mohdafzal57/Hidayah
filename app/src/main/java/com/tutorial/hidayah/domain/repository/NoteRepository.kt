package com.tutorial.hidayah.domain.repository

import com.tutorial.hidayah.data.local.AppDatabase
import com.tutorial.hidayah.data.local.NoteEntity
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NoteRepository @Inject constructor(
    private val noteDatabase: AppDatabase
) {
    private val noteDao = noteDatabase.noteDao()

    fun getAllNotes() = noteDao.getAllNotes()

    suspend fun insert(noteEntity: NoteEntity) = noteDao.insertNote(noteEntity)

    suspend fun delete(noteEntity: NoteEntity) = noteDao.deleteNote(noteEntity)

    suspend fun update(noteEntity: NoteEntity) = noteDao.updateNote(noteEntity)

    fun getNoteById(id: Long) = noteDao.getNoteById(id)
}
