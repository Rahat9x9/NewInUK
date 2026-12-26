package com.rahatgul.newinuk.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class DocumentType(val label: String) {
    PASSPORT("Passport"), VISA_E_VISA("Visa / eVisa status"),
    BRP_OR_SHARE_CODE("Right-to-work share code"), DBS("DBS certificate"),
    SIA_LICENCE("SIA licence"), DRIVING_LICENCE("Driving licence"),
    DEGREE("Degree certificate"), TENANCY("Tenancy agreement"),
    COUNCIL_TAX("Council tax bill"), OTHER("Other document")
}

enum class ExpiryState { OK, DUE_SOON, URGENT, EXPIRED, NO_EXPIRY }

@Entity(tableName = "documents")
data class VaultDocument(
    @PrimaryKey val id: String,
    val type: DocumentType,
    val title: String,
    /** Reference/number is stored only on-device, encrypted at rest by Room+SQLCipher in production. */
    val reference: String = "",
    val expiryEpochDay: Long? = null,
    val localFilePath: String? = null,
    val notes: String = "",
)

data class ExpiryAlert(
    val document: VaultDocument,
    val state: ExpiryState,
    val daysLeft: Long?,
    val messageEn: String,
    val messageUr: String,
)
