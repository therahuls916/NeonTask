// FileName: AddEditTaskScreen.kt
package com.rahul.auric.neontask.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.rahul.auric.neontask.data.Task
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditTaskScreen(
    onNavigateBack: () -> Unit,
    viewModel: TaskViewModel,
    taskId: Int
) {
    val context = LocalContext.current
    val isNewTask = taskId == -1
    val taskState by viewModel.getTaskById(taskId).collectAsState(initial = null)

    var title by remember { mutableStateOf(TextFieldValue("")) }
    var description by remember { mutableStateOf(TextFieldValue("")) }
    var category by remember { mutableStateOf("Work") }
    var priority by remember { mutableStateOf("Low") }
    var dueDate by remember { mutableStateOf(System.currentTimeMillis()) }

    val categories = listOf("Work", "Personal", "Shopping", "Health")
    val priorities = listOf("Low", "Medium", "High")

    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }

    LaunchedEffect(taskState) {
        if (!isNewTask && taskState != null) {
            taskState?.let { task ->
                title = TextFieldValue(task.title)
                description = TextFieldValue(task.description ?: "")
                category = task.category
                priority = task.priority
                dueDate = task.dueDate
            }
        }
    }

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(initialSelectedDateMillis = dueDate)
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let { selectedMillis ->
                        val currentCal = Calendar.getInstance().apply { timeInMillis = dueDate }
                        val newCal = Calendar.getInstance().apply { timeInMillis = selectedMillis }
                        currentCal.set(newCal.get(Calendar.YEAR), newCal.get(Calendar.MONTH), newCal.get(Calendar.DAY_OF_MONTH))
                        dueDate = currentCal.timeInMillis
                    }
                    showDatePicker = false
                    showTimePicker = true // Chain to the time picker
                }) { Text("OK") }
            },
            dismissButton = { TextButton(onClick = { showDatePicker = false }) { Text("Cancel") } }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    if (showTimePicker) {
        val calendar = Calendar.getInstance().apply { timeInMillis = dueDate }
        val timePickerState = rememberTimePickerState(initialHour = calendar.get(Calendar.HOUR_OF_DAY), initialMinute = calendar.get(Calendar.MINUTE), is24Hour = false)
        TimePickerDialogWrapper(
            onDismiss = { showTimePicker = false },
            onConfirm = {
                val newCal = Calendar.getInstance().apply { timeInMillis = dueDate }
                newCal.set(Calendar.HOUR_OF_DAY, timePickerState.hour)
                newCal.set(Calendar.MINUTE, timePickerState.minute)
                dueDate = newCal.timeInMillis
                showTimePicker = false
            }
        ) {
            TimePicker(state = timePickerState)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isNewTask) "New Task" else "Edit Task") },
                navigationIcon = { IconButton(onClick = onNavigateBack) { Icon(Icons.Default.ArrowBack, "Back") } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        },
        bottomBar = {
            Column(modifier = Modifier.padding(16.dp)) {
                Button(
                    onClick = {
                        if (title.text.isBlank()) {
                            Toast.makeText(context, "Title cannot be empty", Toast.LENGTH_SHORT).show()
                        } else {
                            val taskToSave = (taskState ?: Task(title = "", description = null, category = "", priority = "", dueDate = 0L)).copy(
                                title = title.text, description = description.text, category = category, priority = priority, dueDate = dueDate
                            )
                            if (isNewTask) viewModel.insert(taskToSave) else viewModel.update(taskToSave)
                            onNavigateBack()
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) { Text("Save") }

                if (!isNewTask) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { taskState?.let { viewModel.delete(it); onNavigateBack() } },
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                    ) { Text("Delete") }
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Task Name") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Description") }, modifier = Modifier.fillMaxWidth().height(120.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(modifier = Modifier.weight(1f)) { Dropdown(label = "Priority", items = priorities, selectedItem = priority, onItemSelected = { priority = it }) }
                Box(modifier = Modifier.weight(1f)) { Dropdown(label = "Category", items = categories, selectedItem = category, onItemSelected = { category = it }) }
            }
            // Use the invisible overlay Box for a reliable click
            Box {
                OutlinedTextField(
                    value = SimpleDateFormat("MM/dd/yyyy, hh:mm a", Locale.getDefault()).format(Date(dueDate)),
                    onValueChange = {},
                    label = { Text("Due Date") },
                    readOnly = true,
                    modifier = Modifier.fillMaxWidth(),
                    trailingIcon = { Icon(Icons.Default.DateRange, "Select Date") }
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .clickable { showDatePicker = true }
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun Dropdown(label: String, items: List<String>, selectedItem: String, onItemSelected: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
        OutlinedTextField(value = selectedItem, onValueChange = {}, readOnly = true, label = { Text(label) }, trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) }, modifier = Modifier.menuAnchor().fillMaxWidth())
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }, modifier = Modifier.background(MaterialTheme.colorScheme.surface)) {
            items.forEach { item -> DropdownMenuItem(text = { Text(item) }, onClick = { onItemSelected(item); expanded = false }) }
        }
    }
}

// A simple wrapper for the TimePicker
@Composable
private fun TimePickerDialogWrapper(onDismiss: () -> Unit, onConfirm: () -> Unit, content: @Composable () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = { TextButton(onClick = onConfirm) { Text("OK") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } },
        text = { content() }
    )
}