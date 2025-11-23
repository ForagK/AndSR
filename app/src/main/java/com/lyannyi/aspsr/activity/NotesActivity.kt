package com.lyannyi.aspsr.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.lyannyi.aspsr.ui.screen.NotesScreen
import com.lyannyi.aspsr.ui.theme.ASPSRTheme
import com.lyannyi.aspsr.viewmodel.NotesViewModel

class NotesActivity : ComponentActivity() {
    private val viewModel: NotesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ASPSRTheme {
                NotesScreen(viewModel)
            }
        }
    }
}