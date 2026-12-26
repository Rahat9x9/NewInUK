package com.rahatgul.newinuk.data.model

enum class PlaceType { RESTAURANT, TAKEAWAY, BUTCHER, GROCERY, MOSQUE }

/**
 * How halal status was established. NewInUK only ever displays a place as
 * "halal" when status == CONFIRMED. Anything else is shown as unverified —
 * never guessed, never inferred from a name, cuisine or neighbourhood.
 */
enum class HalalStatus { CONFIRMED, UNVERIFIED, NOT_HALAL }

enum class HalalEvidence {
    CERTIFICATION_BODY,      // e.g. HMC / HFA certificate seen
    OWNER_CONFIRMED_IN_PERSON,
    MENU_STATES_HALAL,
    COMMUNITY_REPORT,        // weakest: shown as unverified until checked
    NONE
}

data class Place(
    val id: String,
    val name: String,
    val type: PlaceType,
    val area: String,
    val city: String,
    val latitude: Double,
    val longitude: Double,
    val halalStatus: HalalStatus,
    val halalEvidence: HalalEvidence,
    val halalCheckedEpochDay: Long? = null,
    val openingHours: String = "",
    val phone: String? = null,
) {
    /** The single rule the whole UI obeys. */
    val displayAsHalal: Boolean get() = halalStatus == HalalStatus.CONFIRMED &&
        halalEvidence != HalalEvidence.COMMUNITY_REPORT &&
        halalEvidence != HalalEvidence.NONE
}

data class PrayerTimes(
    val fajr: String, val sunrise: String, val dhuhr: String,
    val asr: String, val maghrib: String, val isha: String,
    val methodName: String,
)
