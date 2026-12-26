package com.rahatgul.newinuk

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.*
import com.rahatgul.newinuk.data.model.AppLanguage
import com.rahatgul.newinuk.ui.MainViewModel
import com.rahatgul.newinuk.ui.i18n.stringsFor
import com.rahatgul.newinuk.ui.screens.*
import com.rahatgul.newinuk.ui.theme.NewInUKTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NewInUKTheme { NewInUKApp() } }
    }
}

private data class Tab(val route: String, val icon: ImageVector)

@Composable
fun NewInUKApp(viewModel: MainViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    if (state.loading) {
        Surface { CircularProgressIndicator() }; return
    }
    if (state.profile?.onboardingComplete != true) {
        Surface { OnboardingScreen(onComplete = viewModel::completeOnboarding) }; return
    }
    val s = stringsFor(state.language)
    val nav = rememberNavController()
    val tabs = listOf(
        Tab("home", Icons.Default.Home), Tab("rooms", Icons.Default.Bed),
        Tab("places", Icons.Default.Restaurant), Tab("vault", Icons.Default.Folder),
        Tab("more", Icons.Default.MoreHoriz),
    )
    val labels = mapOf("home" to s.home, "rooms" to s.rooms, "places" to s.halal,
        "vault" to s.vault, "more" to s.jobs)
    val current by nav.currentBackStackEntryAsState()

    Scaffold(
        topBar = {
            @OptIn(ExperimentalMaterial3Api::class)
            TopAppBar(title = { Text("NewInUK") }, actions = {
                TextButton(onClick = {
                    viewModel.setLanguage(
                        if (state.language == AppLanguage.ENGLISH) AppLanguage.URDU
                        else AppLanguage.ENGLISH)
                }) { Text(if (state.language == AppLanguage.ENGLISH) "Roman Urdu" else "English") }
            })
        },
        bottomBar = {
            NavigationBar {
                tabs.forEach { tab ->
                    NavigationBarItem(
                        selected = current?.destination?.route == tab.route,
                        onClick = { nav.navigate(tab.route) { launchSingleTop = true } },
                        icon = { Icon(tab.icon, contentDescription = labels[tab.route]) },
                        label = { Text(labels[tab.route] ?: tab.route) })
                }
            }
        }
    ) { padding ->
        NavHost(nav, startDestination = "home", Modifier.padding(padding)) {
            composable("home") { DashboardScreen(state, viewModel::toggleTask) }
            composable("rooms") { RoomsScreen(state.language) }
            composable("places") { PlacesScreen(state.language, state.profile?.city ?: "") }
            composable("vault") {
                VaultScreen(state.documents, viewModel::saveDocument, viewModel::deleteDocument)
            }
            composable("more") {
                // Jobs, calculator and emergency stacked via a simple segmented host.
                MoreHost(state.language, state.profile?.city ?: "Bournemouth")
            }
        }
    }
}

@Composable
private fun MoreHost(language: AppLanguage, city: String) {
    var section by remember { mutableIntStateOf(0) }
    val s = stringsFor(language)
    androidx.compose.foundation.layout.Column {
        TabRow(selectedTabIndex = section) {
            listOf(s.jobs, s.calculator, s.emergency).forEachIndexed { i, label ->
                Tab(selected = section == i, onClick = { section = i },
                    text = { Text(label) })
            }
        }
        when (section) {
            0 -> JobsScreen(language)
            1 -> CalculatorScreen(city)
            else -> EmergencyScreen(language)
        }
    }
}
