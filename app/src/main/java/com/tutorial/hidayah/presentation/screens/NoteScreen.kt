package com.tutorial.hidayah.presentation.screens

import android.media.MediaPlayer
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.traversalIndex
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.tutorial.hidayah.R
import com.tutorial.hidayah.data.local.NoteEntity
import com.tutorial.hidayah.presentation.navigation.Screen
import com.tutorial.hidayah.presentation.viewmodels.NoteViewModel

@Composable
fun NoteScreen(
    navController: NavController,
    noteViewModel: NoteViewModel = hiltViewModel(),
) {
    val searchText by noteViewModel.searchText.collectAsState()
    val queryNotes by noteViewModel.notes.collectAsState()
    val isSearching by noteViewModel.isSearching.collectAsState()
    val allNotes by noteViewModel.getAllNotes.collectAsState(initial = emptyList())
    val selectedNoteEntities = remember { mutableStateListOf<NoteEntity>() }
    var showDialog by remember { mutableStateOf(false) }
    var noteEntityToDelete by remember { mutableStateOf<NoteEntity?>(null) }
    val context = LocalContext.current
    val noteDeleted by noteViewModel.noteDeleted
    if (noteDeleted) {
        LaunchedEffect(true) {
            val mediaPlayer = MediaPlayer.create(context, R.raw.fast_swipe)
            mediaPlayer.start()
            mediaPlayer.setOnCompletionListener {
                it.release()
            }
            // Reset the deletion state after playing the sound
            noteViewModel.resetDeletionState()
        }
    }
    Scaffold(
        topBar = {
            Box(
                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp).padding(top = 32.dp),
                contentAlignment = Alignment.TopCenter // Align to the top
            ) { Row(Modifier.fillMaxWidth()) {
                IconButton(onClick = {navController.popBackStack()},
                    ) { Icon(Icons.AutoMirrored.Filled.ArrowBack,null) }
                SearchBarSample(searchText, allNotes, isSearching, noteViewModel)
            } }
        },
        floatingActionButton = {
            if(selectedNoteEntities.isEmpty())
                FloatingActionButton(onClick = {navController.navigate(Screen.HomeScreens.NoteDetail.hRoute + "/${0L}")},
                    modifier = Modifier.padding(end = 8.dp, bottom = 32.dp)
                    ) {
                    Box(
                        modifier = Modifier
                            .size(60.dp)
                            .background(Color(0xFF25888D)),
                        contentAlignment = Alignment.Center,

                        ){
                        Icon(
                            Icons.Filled.Edit, contentDescription = null,
                            modifier = Modifier.size(30.dp),
                            tint = Color.White
                        )
                    }
                }
        },
    ) { padding -> Modifier.padding(padding)
        Box(
            modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)
        ){
            Column(
                modifier = Modifier.padding(horizontal = 8.dp)
            ) {
                LazyColumn(
                    contentPadding = padding,
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.semantics { traversalIndex = 1f }
                ) {
                    item {
                        if (queryNotes.isEmpty()) {
                            Box(
                                modifier = Modifier
                                    .fillParentMaxSize()
                                    .padding(bottom = 100.dp), // Adjust padding to center it better visually
                                contentAlignment = Alignment.Center
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.EditNote,
                                        contentDescription = "No notes",
                                        modifier = Modifier.size(120.dp),
                                        tint = Color.Gray.copy(alpha = 0.5f)
                                    )
                                    Text(text = "No notes found",
                                        color = Color.Gray.copy(alpha = 0.7f))
                                }
                            }
                        }
                    }
                    items(queryNotes) { note ->
                        NoteItem(
                            noteEntity = note,
                            isSelected = selectedNoteEntities.contains(note),
                            onSeleted = {
                                if (selectedNoteEntities.contains(note)) {
                                    selectedNoteEntities.remove(note)
                                } else {
                                    selectedNoteEntities.add(note)
                                }
                            },
                            onDelete = {
                                noteEntityToDelete = note
                                showDialog = true
                            },
                            onEdit = {
                                navController.navigate(Screen.HomeScreens.NoteDetail.hRoute + "/${note.id}")
                            }
                        )
                    }

                }
                CustomDeleteConfirmationDialog(
                    showDialog = showDialog,
                    onDismissRequest = { showDialog = false }) {
                    noteEntityToDelete?.let {
                            note -> noteViewModel.deleteNote(note)
                    }
                    selectedNoteEntities.clear()
                    showDialog = false
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun NoteItem(
    noteEntity: NoteEntity,
    isSelected:Boolean,
    onSeleted:(NoteEntity)->Unit,
    onDelete:()->Unit,
    onEdit:(NoteEntity)->Unit
) {

    //  in this , i have to delete all selected items which is not done by now.!!
    var text1 = noteEntity.title
    var text2 = noteEntity.description
    if(noteEntity.title.isEmpty()){
            text1 = noteEntity.description
        text2 = "No Text"
    }
    if(noteEntity.description.isEmpty()){
           text1 = noteEntity.title
        text2 = "No Text"
    }
    val backgroundColor = if (isSelected) Color.LightGray.copy(alpha = 0.2f) else MaterialTheme.colorScheme.surface
    Box(
        modifier = Modifier
            .padding(vertical = 2.dp, horizontal = 10.dp)
            .clip(MaterialTheme.shapes.medium)
            .background(backgroundColor)
            .fillMaxWidth()
            .semantics { traversalIndex = 2f }
            .combinedClickable(
                onClick = {
                   if(!isSelected) onEdit(noteEntity)
                },
                onLongClick = {onSeleted(noteEntity)}
            ),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp),
        ) {
            Column(
                modifier = Modifier.padding(vertical = 16.dp).weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = text1,
                    fontSize = MaterialTheme.typography.titleLarge.copy(
                        fontSize = 20.sp
                    ).fontSize,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = text2,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                    maxLines = 4,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = noteEntity.date,
                    color = Color.Gray,
                    fontSize = MaterialTheme.typography.labelMedium.fontSize
                )

            }
            if (isSelected)
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(MaterialTheme.shapes.extraLarge)
                        .background(Color(0xFF25888D)),
                    contentAlignment = Alignment.Center,
                    ){
                    IconButton(onClick = onDelete) {
                        Icon(
                            Icons.Filled.Delete,
                            contentDescription = "Delete",
                            tint = Color.White
                        )
                    }
                }
        }
    }
}



@Composable
fun SearchBarSample(
    searchText: String,
    noteEntities: List<NoteEntity>,
    isSearching: Boolean,
    noteViewModel: NoteViewModel,
) {
  TextField(
            value = searchText,
            onValueChange = noteViewModel::onSearchTextChange,
            placeholder = { Text("Search notes", lineHeight = 10.sp) },
            modifier = Modifier.fillMaxWidth().height(50.dp).padding(end=8.dp),
            leadingIcon = {Icon(Icons.Default.Search, contentDescription = null, modifier = Modifier.padding(start = 16.dp))},
            shape = MaterialTheme.shapes.extraLarge,
            colors = TextFieldDefaults.colors(
                cursorColor = Color.Blue,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                focusedContainerColor = Color.Gray.copy(alpha = 0.15f),   // Background color when focused
                unfocusedContainerColor = Color.Gray.copy(alpha = 0.1f),
            ),
        )
    }




@Composable
fun CustomDeleteConfirmationDialog(
    showDialog: Boolean,
    onDismissRequest: () -> Unit,
    onDeleteConfirm: () -> Unit,
) {
    if (showDialog) {
        AlertDialog(
            onDismissRequest = onDismissRequest,
            confirmButton = {
                TextButton(
                    onClick = onDeleteConfirm,
                    colors = ButtonDefaults.textButtonColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainer,
                        contentColor = MaterialTheme.colorScheme.error // Red color for Delete
                    ),
                    modifier =Modifier.height(50.dp).width(90.dp)// Padding for the button
                ) {
                    Text("Delete")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = onDismissRequest,
                    colors = ButtonDefaults.textButtonColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainer,
                        contentColor = MaterialTheme.colorScheme.onSurface // Red color for Delete
                    ),
                    modifier = Modifier.padding(end = 38.dp).height(50.dp).width(90.dp)
                ) {
                    Text("Cancel",)
                }
            },
            title = {
                Text(
                    text = "Delete notes",
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            text = {
                Text(
                    text = "Delete 1 item?",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            modifier = Modifier
                .clip(RoundedCornerShape(28.dp)) // Rounded corners
                .padding(16.dp) // Margin for the dialog
                .fillMaxWidth(1f), // Dialog width
            shape = RoundedCornerShape(28.dp), // Shape of dialog itself
            containerColor = MaterialTheme.colorScheme.surface // Background color for the dialog
        )
    }
}
