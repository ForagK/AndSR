package com.lyannyi.aspsr.item

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.lyannyi.aspsr.entity.Note
import com.lyannyi.aspsr.ui.dialog.NoteDialog
import java.text.SimpleDateFormat
import java.util.Locale
import androidx.compose.ui.text.style.TextOverflow

@Composable
fun NoteItem(
    note: Note,
    onUpdate: (Note) -> Unit,
    onDelete: (Note) -> Unit
    )
{
    val dateFormat = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
    val formattedDate = dateFormat.format(note.creationDate)

    var showNoteEditDialog by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = { showNoteEditDialog = true }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = note.text,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = formattedDate
            )
        }
    }
    NoteDialog(
        showDialog = showNoteEditDialog,
        note = note,
        onDismiss = { showNoteEditDialog = false },
        onConfirm = onUpdate,
        onDelete = onDelete
    )
}