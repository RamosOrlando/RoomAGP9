package com.stephen.nnamani

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.stephen.nnamani.presentation.TaskScreen
import com.stephen.nnamani.presentation.TaskViewModel
import com.stephen.nnamani.ui.theme.RoomExampleAppTheme
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.collectLatest

class MainActivity : ComponentActivity() {

    private val deepLinks = MutableSharedFlow<Uri>(replay = 1, extraBufferCapacity = 1)
    private val viewModel: TaskViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        handleIntent(intent)
        enableEdgeToEdge()
        setContent {
            RoomExampleAppTheme {
                LaunchedEffect(Unit) {
                    deepLinks.collectLatest { uri ->
                        // Aquí puedes manejar el deep link, por ejemplo, navegar a una pantalla específica.
                    }
                }

                val state by viewModel.state.collectAsStateWithLifecycle()
                TaskScreen(
                    state = state,
                    onClearClick = { viewModel.clearAll() },
                    onAddClick = { title -> viewModel.addTask(title) },
                    onToggleTask = { task -> viewModel.toggleTask(task) }
                )
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        handleIntent(intent)
    }

    private fun handleIntent(intent: Intent?) {
        intent?.data?.let {
            deepLinks.tryEmit(it)
        }
    }
}
