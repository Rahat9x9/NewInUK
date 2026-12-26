package com.rahatgul.newinuk.data.model

data class RoomListing(
    val id: String,
    val title: String,
    val area: String,
    val city: String,
    val monthlyRentGbp: Int,
    val billsIncluded: Boolean,
    val depositGbp: Int,
    val landlordVerified: Boolean,
    val viewingOffered: Boolean,
    val photosCount: Int,
    val description: String,
    /** Signals used by [com.rahatgul.newinuk.domain.ScamRiskScorer]. */
    val signals: ScamSignals,
)

data class ScamSignals(
    /** Rent far below the local median for the city/room type. */
    val rentVsLocalMedianRatio: Double,
    val asksPaymentBeforeViewing: Boolean,
    val asksGiftCardOrCrypto: Boolean,
    val landlordAbroadStory: Boolean,
    val pressureToPayToday: Boolean,
    val noWrittenContract: Boolean,
    val contactOnlyViaMessagingApp: Boolean,
    val stockPhotosSuspected: Boolean,
)

enum class RiskLevel { LOW, MEDIUM, HIGH, VERY_HIGH }

data class ScamAssessment(
    val score: Int,                 // 0 (safe) .. 100 (almost certainly a scam)
    val level: RiskLevel,
    val reasonsEn: List<String>,
    val reasonsUr: List<String>,
    val adviceEn: String,
    val adviceUr: String,
)
