package com.rahatgul.newinuk.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rahatgul.newinuk.data.model.*
import com.rahatgul.newinuk.domain.DocumentExpiryMonitor
import java.time.LocalDate
import java.util.UUID

/**
 * On-device document vault: visa, DBS, SIA, passport expiries with
 * 90/30-day warnings. Nothing leaves the phone by default.
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun VaultScreen(documents: List<VaultDocument>, onSave: (VaultDocument) -> Unit,
                onDelete: (VaultDocument) -> Unit) {
    var title by remember { mutableStateOf("") }
    var type by remember { mutableStateOf(DocumentType.VISA_E_VISA) }
    var months by remember { mutableStateOf("12") }
    val today = LocalDate.now().toEpochDay()

    LazyColumn(Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Text("Document vault", style = MaterialTheme.typography.headlineSmall)
            Text("Stored on this phone only. Warnings start 90 days before expiry.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        items(documents) { doc ->
            val days = doc.expiryEpochDay?.minus(today)
            val state = DocumentExpiryMonitor.stateFor(days)
            Card(Modifier.fillMaxWidth()) {
                Row(Modifier.padding(14.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column(Modifier.weight(1f)) {
                        Text(doc.title, style = MaterialTheme.typography.titleSmall)
                        Text(doc.type.label + (days?.let { " • $it days left" } ?: ""),
                            style = MaterialTheme.typography.bodySmall,
                            color = if (state == ExpiryState.EXPIRED || state == ExpiryState.URGENT)
                                MaterialTheme.colorScheme.error
                            else MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    TextButton(onClick = { onDelete(doc) }) { Text("Delete") }
                }
            }
        }
        item {
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Add document", style = MaterialTheme.typography.titleMedium)
                    OutlinedTextField(title, { title = it }, label = { Text("Title") },
                        modifier = Modifier.fillMaxWidth(), singleLine = true)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        DocumentType.entries.take(6).forEach { t ->
                            FilterChip(type == t, { type = t }, label = { Text(t.label) })
                        }
                    }
                    OutlinedTextField(months, { months = it.filter(Char::isDigit) },
                        label = { Text("Expires in (months)") },
                        modifier = Modifier.fillMaxWidth(), singleLine = true)
                    Button(onClick = {
                        if (title.isNotBlank()) {
                            onSave(VaultDocument(UUID.randomUUID().toString(), type, title.trim(),
                                expiryEpochDay = LocalDate.now()
                                    .plusMonths(months.toLongOrNull() ?: 12).toEpochDay()))
                            title = ""
                        }
                    }, modifier = Modifier.fillMaxWidth()) { Text("Save to vault") }
                }
            }
        }
    }
}
