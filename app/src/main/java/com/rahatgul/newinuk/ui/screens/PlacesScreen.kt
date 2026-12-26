package com.rahatgul.newinuk.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rahatgul.newinuk.data.SampleData
import com.rahatgul.newinuk.data.model.AppLanguage
import com.rahatgul.newinuk.domain.HalalFilter
import com.rahatgul.newinuk.domain.PrayerTimeCalculator
import com.rahatgul.newinuk.ui.i18n.stringsFor
import java.time.LocalDate
import java.util.TimeZone

/**
 * Verified halal + mosque + prayer times.
 * The trust rule is visible in the UI: confirmed and unverified are separate
 * sections, and unverified is never dressed up as halal.
 */
@Composable
fun PlacesScreen(language: AppLanguage, city: String) {
    val s = stringsFor(language)
    val places = SampleData.places
    // Bournemouth coordinates as the demo default; production uses device location.
    val times = PrayerTimeCalculator.calculate(50.7195, -1.8808,
        LocalDate.now().toEpochDay(),
        TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 3_600_000.0)

    LazyColumn(Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Text("$city • ${s.halal} & ${s.mosque}", style = MaterialTheme.typography.headlineSmall)
            Text("Example places shown for demonstration.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        item {
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(s.prayerTimes, style = MaterialTheme.typography.titleMedium)
                    listOf("Fajr" to times.fajr, "Sunrise" to times.sunrise,
                        "Dhuhr" to times.dhuhr, "Asr" to times.asr,
                        "Maghrib" to times.maghrib, "Isha" to times.isha).forEach { (n, t) ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(n); Text(t, style = MaterialTheme.typography.titleSmall)
                        }
                    }
                    Text(times.methodName, style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
        item { Text("✓ ${s.verifiedHalalOnly}", style = MaterialTheme.typography.titleMedium) }
        items(HalalFilter.confirmedHalal(places)) { p ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(14.dp)) {
                    Text(p.name, style = MaterialTheme.typography.titleSmall)
                    Text("${p.area} • Evidence: ${p.halalEvidence.name.replace('_', ' ').lowercase()}",
                        style = MaterialTheme.typography.bodySmall)
                }
            }
        }
        item { Text("? ${s.unverified}", style = MaterialTheme.typography.titleMedium) }
        items(HalalFilter.unverified(places)) { p ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(14.dp)) {
                    Text(p.name, style = MaterialTheme.typography.titleSmall)
                    Text("${p.area} • ${s.unverified}", style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error)
                }
            }
        }
        item { Text(s.mosque, style = MaterialTheme.typography.titleMedium) }
        items(HalalFilter.mosques(places)) { p ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(14.dp)) {
                    Text(p.name, style = MaterialTheme.typography.titleSmall)
                    Text(p.area, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}
