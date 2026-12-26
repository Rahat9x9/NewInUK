package com.rahatgul.newinuk.ui.i18n

import com.rahatgul.newinuk.data.model.AppLanguage

/**
 * English / Roman-Urdu toggle. Roman Urdu is deliberate: many newcomers read
 * it more easily than Urdu script, and it matches how they actually message.
 * Every user-facing string goes through here — no hard-coded UI text.
 */
data class AppStrings(
    val appName: String, val home: String, val checklist: String, val rooms: String,
    val halal: String, val mosque: String, val vault: String, val jobs: String,
    val calculator: String, val emergency: String, val settings: String,
    val welcome: String, val settlementProgress: String, val nextTasks: String,
    val scamCheck: String, val verifiedHalalOnly: String, val unverified: String,
    val prayerTimes: String, val expiryAlerts: String, val monthlyCost: String,
    val language: String,
)

fun stringsFor(lang: AppLanguage): AppStrings = when (lang) {
    AppLanguage.ENGLISH -> AppStrings(
        "NewInUK", "Home", "Checklist", "Rooms", "Halal", "Mosque", "Documents",
        "Jobs", "Cost Calculator", "Emergency", "Settings",
        "Welcome to the UK", "Settlement progress", "Next tasks",
        "Scam-risk check", "Verified halal only", "Unverified — ask before eating",
        "Prayer times", "Expiry alerts", "Estimated monthly cost", "Language")
    AppLanguage.URDU -> AppStrings(
        "NewInUK", "Home", "Checklist", "Room", "Halal", "Masjid", "Documents",
        "Jobs", "Kharcha Calculator", "Emergency", "Settings",
        "UK mein khush amdeed", "Settlement progress", "Agay ke kaam",
        "Scam-risk check", "Sirf verified halal", "Unverified — khane se pehle pooch len",
        "Namaz ke auqat", "Expiry alerts", "Andazan mahana kharcha", "Zuban")
}
