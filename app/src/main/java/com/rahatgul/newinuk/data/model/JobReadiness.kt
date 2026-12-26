package com.rahatgul.newinuk.data.model

data class JobReadinessItem(
    val id: String,
    val titleEn: String,
    val titleUr: String,
    val detailEn: String,
    val detailUr: String,
    val done: Boolean = false,
)

data class CostBreakdown(
    val rent: Int, val councilTax: Int, val utilities: Int, val food: Int,
    val transport: Int, val phone: Int, val other: Int,
) {
    val total: Int get() = rent + councilTax + utilities + food + transport + phone + other
}

data class EmergencyContact(
    val nameEn: String, val nameUr: String,
    val number: String, val detailEn: String, val detailUr: String,
)
