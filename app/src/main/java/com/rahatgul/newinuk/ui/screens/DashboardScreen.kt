package com.rahatgul.newinuk.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rahatgul.newinuk.ui.MainUiState
import com.rahatgul.newinuk.ui.i18n.stringsFor
import java.time.LocalDate

@Composable
fun DashboardScreen(state: MainUiState, onToggleTask: (com.rahatgul.newinuk.data.model.ChecklistTask) -> Unit) {
    val s = stringsFor(state.language)
    val profile = state.profile
    LazyColumn(Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Text("${s.welcome}${profile?.displayName?.takeIf { it.isNotBlank() }?.let { ", $it" } ?: ""}",
                style = MaterialTheme.typography.headlineMedium)
            Text("${profile?.city ?: ""} • ${profile?.visaType?.label ?: ""}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        item {
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(s.settlementProgress, style = MaterialTheme.typography.titleMedium)
                    LinearProgressIndicator(progress = { state.progress },
                        modifier = Modifier.fillMaxWidth().height(10.dp))
                    Text("${(state.progress * 100).toInt()}% • " +
                        "${state.tasks.count { it.done }}/${state.tasks.size}")
                }
            }
        }
        if (state.expiryAlerts.isNotEmpty()) {
            item { Text(s.expiryAlerts, style = MaterialTheme.typography.titleMedium) }
            items(state.expiryAlerts) { alert ->
                Card(colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer)) {
                    Text(if (state.language.name == "URDU") alert.messageUr else alert.messageEn,
                        Modifier.padding(14.dp))
                }
            }
        }
        item { Text(s.nextTasks, style = MaterialTheme.typography.titleMedium) }
        items(state.nextTasks) { task ->
            val overdue = profile != null &&
                task.isOverdue(LocalDate.now().toEpochDay(), profile.arrivalEpochDay)
            Card(Modifier.fillMaxWidth()) {
                Row(Modifier.padding(8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Checkbox(task.done, { onToggleTask(task) })
                    Column(Modifier.weight(1f).padding(top = 10.dp)) {
                        Text(task.title(state.language), style = MaterialTheme.typography.titleSmall)
                        Text(task.detail(state.language), style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                        if (overdue) Text("Overdue", color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.labelMedium)
                    }
                }
            }
        }
    }
}
