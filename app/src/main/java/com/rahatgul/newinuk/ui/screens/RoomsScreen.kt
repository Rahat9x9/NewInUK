package com.rahatgul.newinuk.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.rahatgul.newinuk.data.SampleData
import com.rahatgul.newinuk.data.model.AppLanguage
import com.rahatgul.newinuk.data.model.RiskLevel
import com.rahatgul.newinuk.domain.ScamRiskScorer

/** Room listings with a transparent scam-risk score on every card. */
@Composable
fun RoomsScreen(language: AppLanguage) {
    LazyColumn(Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Text("Rooms & scam check", style = MaterialTheme.typography.headlineSmall)
            Text("Example listings shown for demonstration. Every listing is scored " +
                "before you contact anyone — never pay before viewing.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        items(SampleData.rooms) { room ->
            val a = ScamRiskScorer.assess(room)
            val color = when (a.level) {
                RiskLevel.LOW -> Color(0xFF2E7D5B); RiskLevel.MEDIUM -> Color(0xFFF59E0B)
                RiskLevel.HIGH -> Color(0xFFEA580C); RiskLevel.VERY_HIGH -> Color(0xFFB3261E)
            }
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(room.title, style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.weight(1f))
                        AssistChip(onClick = {}, label = { Text("Risk ${a.score}/100") },
                            colors = AssistChipDefaults.assistChipColors(labelColor = color))
                    }
                    Text("${room.area}, ${room.city} • £${room.monthlyRentGbp}/month" +
                        if (room.billsIncluded) " bills included" else " + bills",
                        style = MaterialTheme.typography.bodyMedium)
                    Text(room.description, style = MaterialTheme.typography.bodySmall)
                    LinearProgressIndicator(progress = { a.score / 100f },
                        modifier = Modifier.fillMaxWidth(), color = color)
                    (if (language == AppLanguage.URDU) a.reasonsUr else a.reasonsEn)
                        .forEach { Text("• $it", style = MaterialTheme.typography.bodySmall) }
                    Text(if (language == AppLanguage.URDU) a.adviceUr else a.adviceEn,
                        style = MaterialTheme.typography.bodyMedium, color = color)
                }
            }
        }
    }
}
