package com.rahatgul.newinuk.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class VisaType(val label: String) {
    STUDENT("Student"), GRADUATE("Graduate"), SKILLED_WORKER("Skilled Worker"),
    HEALTH_CARE("Health & Care Worker"), FAMILY("Family / Spouse"),
    DEPENDANT("Dependant"), ASYLUM("Asylum / Protection"), OTHER("Other")
}

enum class AppLanguage { ENGLISH, URDU }

@Entity(tableName = "profile")
data class UserProfile(
    @PrimaryKey val id: String = "me",
    val displayName: String = "",
    val visaType: VisaType = VisaType.GRADUATE,
    val city: String = "Bournemouth",
    val postcodeArea: String = "",
    /** Epoch day the user arrived (or will arrive) in the UK. */
    val arrivalEpochDay: Long = 0L,
    val hasPartnerOrChildrenInUk: Boolean = false,
    val needsHalalFood: Boolean = true,
    val language: AppLanguage = AppLanguage.ENGLISH,
    val onboardingComplete: Boolean = false,
)
