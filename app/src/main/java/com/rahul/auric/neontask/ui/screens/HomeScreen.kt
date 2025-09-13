// FileName: HomeScreen.kt
package com.rahul.auric.neontask.ui.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rahul.auric.neontask.data.Task

@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: TaskViewModel,
    // Add the navigation callbacks as parameters
    onAddTaskClicked: () -> Unit,
    onEditTaskClicked: (Int) -> Unit
) {
    val activeTasks by viewModel.activeTasks.collectAsStateWithLifecycle()
    val completedTasks by viewModel.completedTasks.collectAsStateWithLifecycle()
    val selectedFilter by viewModel.categoryFilter.collectAsStateWithLifecycle()

    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf("Active", "Completed")
    val categories = listOf("Personal", "Work", "Shopping", "Health")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("NeonTasks") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                // Use the provided callback for navigation
                onClick = onAddTaskClicked,
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Filled.Add, "Add Task", tint = MaterialTheme.colorScheme.onPrimary)
            }
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            PrimaryTabRow(selectedTabIndex = selectedTabIndex) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTabIndex == index,
                        onClick = { selectedTabIndex = index },
                        text = { Text(title) },
                        selectedContentColor = MaterialTheme.colorScheme.primary,
                        unselectedContentColor = Color.Gray
                    )
                }
            }

            if (selectedTabIndex == 0) {
                FilterRow(
                    categories = categories,
                    selectedCategory = selectedFilter,
                    onCategorySelected = { category ->
                        viewModel.setCategoryFilter(category)
                    }
                )
            }

            when (selectedTabIndex) {
                0 -> TaskList(
                    tasks = activeTasks,
                    onTaskCheckedChange = { task, isChecked -> viewModel.update(task.copy(isCompleted = isChecked)) },
                    // Pass the edit callback down to the TaskList
                    onEditClick = { task -> onEditTaskClicked(task.id) },
                    onDeleteClick = { task -> viewModel.delete(task) }
                )
                1 -> TaskList(
                    tasks = completedTasks,
                    onTaskCheckedChange = { task, isChecked -> viewModel.update(task.copy(isCompleted = isChecked)) },
                    // Pass the edit callback down to the TaskList
                    onEditClick = { task -> onEditTaskClicked(task.id) },
                    onDeleteClick = { task -> viewModel.delete(task) }
                )
            }
        }
    }
}

// TaskList now accepts an onEditClick that takes an Int
@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun TaskList(
    tasks: List<Task>,
    onTaskCheckedChange: (Task, Boolean) -> Unit,
    onEditClick: (Task) -> Unit,
    onDeleteClick: (Task) -> Unit
) {
    if (tasks.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("No tasks here!", color = Color.Gray)
        }
    } else {
        LazyColumn {
            items(tasks, key = { it.id }) { task ->
                TaskItem(
                    task = task,
                    modifier = Modifier.animateItemPlacement(),
                    onTaskCheckedChange = { isChecked -> onTaskCheckedChange(task, isChecked) },
                    // The onEditClick here is now correctly called
                    onEditClick = { onEditClick(task) },
                    onDeleteClick = { onDeleteClick(task) }
                )
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FilterRow(
    categories: List<String>,
    selectedCategory: String?,
    onCategorySelected: (String?) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val filterText = selectedCategory ?: "Filter by Category"

    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded },
            modifier = Modifier.weight(1f)
        ) {
            OutlinedTextField(
                value = filterText,
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier.menuAnchor().fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.background(MaterialTheme.colorScheme.surface)
            ) {
                categories.forEach { item ->
                    DropdownMenuItem(text = { Text(item) }, onClick = { onCategorySelected(item); expanded = false })
                }
            }
        }
        if (selectedCategory != null) {
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = { onCategorySelected(null) },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
            ) {
                Text("Clear")
            }
        }
    }
}