package com.rahatgul.newinuk.domain

import com.rahatgul.newinuk.data.model.*

/**
 * Turns document expiry dates into timely warnings. A lapsed visa, DBS or
 * SIA licence can cost a newcomer their job or status — and renewal takes
 * weeks, so warnings start 90 days out, not on the day.
 */
object DocumentExpiryMonitor {

    fun stateFor(daysLeft: Long?): ExpiryState = when {
        daysLeft == null -> ExpiryState.NO_EXPIRY
        daysLeft < 0 -> ExpiryState.EXPIRED
        daysLeft <= 30 -> ExpiryState.URGENT
        daysLeft <= 90 -> ExpiryState.DUE_SOON
        else -> ExpiryState.OK
    }

    fun alerts(documents: List<VaultDocument>, todayEpochDay: Long): List<ExpiryAlert> =
        documents.mapNotNull { doc ->
            val days = doc.expiryEpochDay?.minus(todayEpochDay)
            val state = stateFor(days)
            if (state == ExpiryState.OK || state == ExpiryState.NO_EXPIRY) null
            else ExpiryAlert(doc, state, days,
                messageEn(doc, state, days), messageUr(doc, state, days))
        }.sortedBy { it.daysLeft ?: Long.MAX_VALUE }

    private fun messageEn(doc: VaultDocument, state: ExpiryState, days: Long?) = when (state) {
        ExpiryState.EXPIRED -> "${doc.title} expired ${-(days ?: 0)} days ago. Renew immediately — working or travelling on it may be unlawful."
        ExpiryState.URGENT -> "${doc.title} expires in $days days. Start renewal now; processing can take weeks."
        else -> "${doc.title} expires in $days days. Plan renewal and gather documents."
    }
    private fun messageUr(doc: VaultDocument, state: ExpiryState, days: Long?) = when (state) {
        ExpiryState.EXPIRED -> "${doc.title} ${-(days ?: 0)} din pehle expire ho gaya. Foran renew karen."
        ExpiryState.URGENT -> "${doc.title} $days din mein expire hoga. Abhi renewal shuru karen."
        else -> "${doc.title} $days din mein expire hoga. Renewal ka plan banayen."
    }
}
