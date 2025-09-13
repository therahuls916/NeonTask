// FileName: TaskItem.kt
package com.rahul.auric.neontask.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rahul.auric.neontask.data.Task
import com.rahul.auric.neontask.ui.theme.PriorityHigh
import com.rahul.auric.neontask.ui.theme.PriorityLow
import com.rahul.auric.neontask.ui.theme.PriorityMedium
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun TaskItem(task: Task, onTaskCheckedChange: (Boolean) -> Unit, onEditClick: () -> Unit, onDeleteClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp), shape = MaterialTheme.shapes.medium, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.fillMaxHeight().width(6.dp).background(getPriorityColor(task.priority)))
            Checkbox(checked = task.isCompleted, onCheckedChange = onTaskCheckedChange, colors = CheckboxDefaults.colors(checkedColor = MaterialTheme.colorScheme.primary, uncheckedColor = Color.Gray))
            Column(modifier = Modifier.weight(1f).padding(vertical = 8.dp)) {
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleLarge.copy(fontSize = 18.sp),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    textDecoration = if (task.isCompleted) TextDecoration.LineThrough else TextDecoration.None,
                    color = if (task.isCompleted) Color.Gray else MaterialTheme.colorScheme.onSurface
                )
                if (task.description?.isNotBlank() == true) {
                    Text(text = task.description, style = MaterialTheme.typography.bodyMedium, color = Color.LightGray, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TextChip(text = SimpleDateFormat("MMM dd, hh:mm a", Locale.getDefault()).format(Date(task.dueDate)))
                    TextChip(text = task.category)
                }
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(end = 4.dp)) {
                IconButton(onClick = onEditClick) { Icon(Icons.Default.Edit, "Edit Task", tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(20.dp)) }
                IconButton(onClick = onDeleteClick) { Icon(Icons.Default.Delete, "Delete Task", tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(20.dp)) }
            }
        }
    }
}

@Composable
private fun TextChip(text: String) {
    Text(text = text, modifier = Modifier.clip(MaterialTheme.shapes.small).background(Color.DarkGray.copy(alpha = 0.5f)).padding(horizontal = 8.dp, vertical = 4.dp), fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
}

private fun getPriorityColor(priority: String): Color {
    return when (priority.lowercase()) { "high" -> PriorityHigh; "medium" -> PriorityMedium; "low" -> PriorityLow; else -> Color.Gray }
}