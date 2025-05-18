package com.tutorial.hidayah.presentation.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.tutorial.hidayah.R
import com.tutorial.hidayah.data.local.NoteEntity
import com.tutorial.hidayah.presentation.viewmodels.NoteViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.Stack

fun getFormattedDate(): String {
    val date = Date()
    val formatter = SimpleDateFormat(
        "dd MMM yyyy, hh:mm a",
        Locale.getDefault()
    )  // e.g., "01 Nov 2024, 02:30:15 PM"
    return formatter.format(date)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteCreate(
    navController: NavHostController,
    noteId: Long,
    viewModel: NoteViewModel = hiltViewModel(),
) {
    val history = remember { Stack<String>() }
    val storeHistory = remember { Stack<String>() }
    val title = viewModel.noteTitle.value
    val description = viewModel.noteDescription.value
    val characters = description.length
    var isDescriptionEditing by remember { mutableStateOf(false) }
    val keyboardController = LocalSoftwareKeyboardController.current
    val noteEntity = viewModel.getNoteById(noteId)
        .collectAsState(initial = NoteEntity(0L, "", "", "", 0)).value
    LaunchedEffect(noteEntity) {
        if (noteId != 0L) {
            viewModel.onNoteTitleChange(noteEntity.title)
            viewModel.onNoteDescriptionChange(noteEntity.description)
            viewModel.onCharactersChange(noteEntity.characters)
        } else {
            viewModel.onNoteTitleChange("")
            viewModel.onNoteDescriptionChange("")
            viewModel.onCharactersChange(0)
        }

    }
    BackHandler {
        if (title.isNotEmpty() || description.isNotEmpty()) {
            if (noteId != 0L) { // Update note
                viewModel.updateNote(
                    NoteEntity(
                        id = noteId,
                        title = title,
                        description = description,
                        date = getFormattedDate(),
                        characters = characters
                    )
                )
            } else { // Add new note
                viewModel.addNote(
                    NoteEntity(
                        id = 0L,
                        title = title,
                        description = description,
                        date = getFormattedDate(),
                        characters = characters
                    )
                )
            }
        }
        navController.popBackStack()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                colors = topAppBarColors(MaterialTheme.colorScheme.background),
                title = { },
                navigationIcon = {
                    IconButton(onClick = {
                        if (title.isNotEmpty() || description.isNotEmpty()) {
                            if (noteId != 0L) { // Update note
                                viewModel.updateNote(
                                    NoteEntity(
                                        id = noteId,
                                        title = title,
                                        description = description,
                                        date = getFormattedDate(),
                                        characters = characters
                                    )
                                )
                            } else { // Add new note
                                viewModel.addNote(
                                    NoteEntity(
                                        id = 0L,
                                        title = title,
                                        description = description,
                                        date = getFormattedDate(),
                                        characters = characters
                                    )
                                )
                            }
                        }
                        navController.popBackStack()
                    }) {
                        Icon(
                            Icons.AutoMirrored.Default.ArrowBack,
                            contentDescription = "Add"
                        )
                    }
                },
                actions = {
                    if (isDescriptionEditing) {
                        IconButton(
                            onClick = {
                                if (history.isNotEmpty()) {
                                    val last = history.pop()
                                    storeHistory.push(last)
                                    viewModel.onNoteDescriptionChange(last)
                                } else {
                                    viewModel.onNoteDescriptionChange("")
                                }
                            },
                            enabled = history.isNotEmpty()
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.baseline_undo_24),
                                contentDescription = "Undo"
                            )
                        }
                        IconButton(
                            onClick = {
                                if (storeHistory.isNotEmpty()) {
                                    val last = storeHistory.pop()
                                    history.push(last)
                                    viewModel.onNoteDescriptionChange(last)
                                }
                            },
                            enabled = storeHistory.isNotEmpty()
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.baseline_redo_24),
                                contentDescription = "Redo"
                            )
                        }
                    }
                    IconButton(onClick = {
                        keyboardController?.hide()
                    }) {
                        Icon(
                            Icons.Default.Check,
                            contentDescription = "Hide Keyboard"
                        )
                    }
                }
            )
        },
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 8.dp)
        ) {
            NoteTextField(
                viewModel = viewModel,
                title = title,
                onDescriptionChange = {
                    isDescriptionEditing = false
                }
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    getFormattedDate(),
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 16.dp, end = 12.dp),
                    color = Color.Gray.copy(1f)
                )
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(13.dp)
                        .background(Color.Gray.copy(0.3f))
                        .padding(horizontal = 8.dp)
                )
                Text(
                    "$characters characters",
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 12.dp),
                    color = Color.Gray.copy(1f)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            NoteTextField2(
                viewModel = viewModel,
                value = description,
                history = history,
            ) {
                isDescriptionEditing = true
            }
        }
    }
}

@Composable
fun NoteTextField2(
    viewModel: NoteViewModel,
    value: String,
    history: Stack<String>,
    onDescriptionChange: () -> Unit,
) {
    val focusRequester = remember { FocusRequester() }
    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }
    TextField(
        modifier = Modifier.focusRequester(focusRequester),
        textStyle = TextStyle(fontSize = 16.sp),
        value = value,
        onValueChange = { a ->
            if (a.lastOrNull() == ' ') {
                history.push(value)
            }
            viewModel.onNoteDescriptionChange(a)
            onDescriptionChange()
        },
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        keyboardOptions = KeyboardOptions.Default.copy(capitalization = KeyboardCapitalization.Sentences),
        placeholder = {
            Text("Start typing ", fontSize = 18.sp, color = Color.Gray.copy(0.5f))
        },
    )
}

@Composable
fun NoteTextField(
    viewModel: NoteViewModel,
    title: String,
    onDescriptionChange: () -> Unit,
) {
    TextField(
        textStyle = TextStyle(fontSize = 24.sp),
        value = title,
        onValueChange = { newTitle ->
            viewModel.onNoteTitleChange(newTitle)
            onDescriptionChange()
        },
        placeholder = {
            Text("Title", fontSize = 24.sp, color = Color.Gray.copy(0.5f))
        },
        keyboardOptions = KeyboardOptions.Default.copy(capitalization = KeyboardCapitalization.Sentences),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        )
    )
}

