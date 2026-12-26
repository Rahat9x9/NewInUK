package com.rahatgul.newinuk.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rahatgul.newinuk.data.model.*
import java.time.LocalDate

/**
 * Personalisation in under a minute: visa type, city, arrival date.
 * Everything else (checklist, costs, places) adapts from these answers.
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun OnboardingScreen(onComplete: (UserProfile) -> Unit) {
    var name by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("Bournemouth") }
    var visa by remember { mutableStateOf(VisaType.GRADUATE) }
    var language by remember { mutableStateOf(AppLanguage.ENGLISH) }
    var halal by remember { mutableStateOf(true) }
    var family by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("NewInUK", style = MaterialTheme.typography.headlineLarge)
        Text("Your first months in the UK, step by step — room, halal food, mosque, " +
            "bank, GP, work and documents, without the scams.",
            style = MaterialTheme.typography.bodyLarge)
        OutlinedTextField(name, { name = it }, label = { Text("Your name") },
            modifier = Modifier.fillMaxWidth(), singleLine = true)
        OutlinedTextField(city, { city = it }, label = { Text("City in the UK") },
            modifier = Modifier.fillMaxWidth(), singleLine = true)
        Text("Visa type", style = MaterialTheme.typography.titleMedium)
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            VisaType.entries.forEach { v ->
                FilterChip(selected = visa == v, onClick = { visa = v },
                    label = { Text(v.label) })
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("I need halal food"); Switch(halal, { halal = it })
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Partner / children with me in the UK"); Switch(family, { family = it })
        }
        Text("Language / Zuban", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(language == AppLanguage.ENGLISH, { language = AppLanguage.ENGLISH },
                label = { Text("English") })
            FilterChip(language == AppLanguage.URDU, { language = AppLanguage.URDU },
                label = { Text("Roman Urdu") })
        }
        Button(onClick = {
            onComplete(UserProfile(displayName = name.trim(), visaType = visa,
                city = city.trim().ifBlank { "Bournemouth" },
                arrivalEpochDay = LocalDate.now().toEpochDay(),
                hasPartnerOrChildrenInUk = family, needsHalalFood = halal,
                language = language))
        }, modifier = Modifier.fillMaxWidth().height(54.dp)) {
            Text("Build my settlement plan")
        }
    }
}
