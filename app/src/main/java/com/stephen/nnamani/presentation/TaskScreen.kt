package com.stephen.nnamani.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.stephen.nnamani.data.TaskEntity

// TaskScreen.kt - La pantalla principal que une todo
@Composable
fun TaskScreen(
    state: TaskViewModel.State,
    onAddClick: (String) -> Unit,
    onToggleTask: (TaskEntity) -> Unit,
    onClearClick: () -> Unit,
) {
    Scaffold(
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 48.dp),
                contentAlignment = Alignment.Center,
            ) {
                Button(onClick = onClearClick) {
                    Text(
                        "CLEAR ALL TASKS",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
        }
    ) { paddingValues ->
        var text by remember { mutableStateOf("") }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp, vertical = 16.dp)
        ) {
            // Sección para añadir nueva tarea
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                OutlinedTextField(
                    modifier = Modifier.weight(1f),
                    value = text,
                    onValueChange = { text = it },
                    label = {
                        Text(
                            "Enter a New Task...",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                        )
                    },
                    singleLine = true,
                )
                Button(
                    onClick = {
                        if (text.isNotBlank()) {
                            onAddClick(text)
                            text = ""
                        }
                    }
                ) {
                    Text(
                        text = "ADD",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Lista de tareas o mensaje de lista vacía
            if (state.tasks.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        text = "No tasks yet. Add a new one!",
                        fontSize = 24.sp,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    items(
                        state.tasks,
                        key = { it.id }
                    ) { task ->
                        TaskRow(
                            task = task,
                            onToggle = { onToggleTask(task) }
                        )
                    }
                }
            }
        }
    }
}