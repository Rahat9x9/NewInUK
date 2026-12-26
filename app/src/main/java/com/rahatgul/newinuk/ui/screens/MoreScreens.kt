package com.rahatgul.newinuk.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rahatgul.newinuk.data.SampleData
import com.rahatgul.newinuk.data.model.AppLanguage
import com.rahatgul.newinuk.domain.CostOfLivingCalculator
import kotlin.math.roundToInt

@Composable
fun JobsScreen(language: AppLanguage) {
    LazyColumn(Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Text("Job readiness", style = MaterialTheme.typography.headlineSmall)
            Text("What UK employers ask for, in order. Honest answers about your " +
                "visa and sponsorship position build trust — never hide them.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        items(SampleData.jobReadiness) { item ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(14.dp)) {
                    Text(if (language == AppLanguage.URDU) item.titleUr else item.titleEn,
                        style = MaterialTheme.typography.titleSmall)
                    Text(if (language == AppLanguage.URDU) item.detailUr else item.detailEn,
                        style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
fun CalculatorScreen(city: String) {
    var billsIncluded by remember { mutableStateOf(true) }
    var takeHome by remember { mutableStateOf("1600") }
    val cost = CostOfLivingCalculator.estimate(city, billsIncluded)
    val wage = CostOfLivingCalculator.requiredHourlyWage(cost.total)
    LazyColumn(Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Text("Cost of living — $city", style = MaterialTheme.typography.headlineSmall)
            Text("Estimates for a single room, to plan with — always check real listings.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        item {
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Bills included in rent"); Switch(billsIncluded, { billsIncluded = it })
                    }
                    listOf("Rent" to cost.rent, "Utilities" to cost.utilities,
                        "Food" to cost.food, "Transport" to cost.transport,
                        "Phone" to cost.phone, "Other" to cost.other).forEach { (n, v) ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(n); Text("£$v")
                        }
                    }
                    HorizontalDivider()
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Monthly total", style = MaterialTheme.typography.titleMedium)
                        Text("£${cost.total}", style = MaterialTheme.typography.titleMedium)
                    }
                    Text("You need about £${(wage * 100).roundToInt() / 100.0}/hour " +
                        "(40h/week) to cover this with a small savings buffer.",
                        style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
        item {
            OutlinedTextField(takeHome, { takeHome = it.filter(Char::isDigit) },
                label = { Text("Your monthly take-home pay (£)") },
                modifier = Modifier.fillMaxWidth(), singleLine = true)
            Spacer(Modifier.height(8.dp))
            Text(CostOfLivingCalculator.affordability(cost.total, takeHome.toIntOrNull() ?: 0),
                style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
fun EmergencyScreen(language: AppLanguage) {
    LazyColumn(Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { Text("Emergency & help", style = MaterialTheme.typography.headlineSmall) }
        items(SampleData.emergency) { c ->
            Card(Modifier.fillMaxWidth()) {
                Row(Modifier.padding(14.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column(Modifier.weight(1f)) {
                        Text(if (language == AppLanguage.URDU) c.nameUr else c.nameEn,
                            style = MaterialTheme.typography.titleSmall)
                        Text(if (language == AppLanguage.URDU) c.detailUr else c.detailEn,
                            style = MaterialTheme.typography.bodySmall)
                    }
                    Text(c.number, style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary)
                }
            }
        }
    }
}
