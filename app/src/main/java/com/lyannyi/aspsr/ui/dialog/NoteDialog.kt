package com.lyannyi.aspsr.ui.dialog

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.lyannyi.aspsr.entity.Note
import kotlin.text.isNotBlank

@Composable
fun NoteDialog(
    note: Note,
    showDialog: Boolean,
    onDismiss: () -> Unit,
    onConfirm: (note: Note) -> Unit,
    onDelete: (note: Note) -> Unit
) {
    if (!showDialog) return

    var text by remember { mutableStateOf(note.text) }

    AlertDialog(
        onDismissRequest = onDismiss,
        text = {
            Column {
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it },
                    label = { Text("Text") }
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (text.isNotBlank()) {
                        val updatedNote = note.copy(
                            text = text
                        )
                        onConfirm(updatedNote)
                        onDismiss()
                    }
                }
            ) {
                Text("Confirm")
            }
        },
        dismissButton = {
            TextButton(onClick = {
                onDelete(note)
                onDismiss()
            }) {
                Text("Delete")
            }
        }
    )
}