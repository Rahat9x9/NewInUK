package com.rahatgul.newinuk

import com.rahatgul.newinuk.data.model.*
import com.rahatgul.newinuk.domain.*
import org.junit.Assert.*
import org.junit.Test

class NewInUKDomainTest {

    @Test fun `graduate plan includes sponsorship horizon, student plan does not`() {
        val grad = SettlementChecklistGenerator.generate(
            UserProfile(visaType = VisaType.GRADUATE, city = "Bournemouth"))
        val student = SettlementChecklistGenerator.generate(
            UserProfile(visaType = VisaType.STUDENT, city = "Bournemouth"))
        assertTrue(grad.any { it.id == "grad-horizon" })
        assertFalse(student.any { it.id == "grad-horizon" })
        assertTrue(student.any { it.id == "student-council" })
        // Ordered by deadline
        assertEquals(grad.sortedBy { it.dueAfterArrivalDays }.map { it.id }, grad.map { it.id })
    }

    @Test fun `classic scam listing scores very high, normal listing low`() {
        fun room(signals: ScamSignals, verified: Boolean, viewing: Boolean) = RoomListing(
            "x", "Room", "Area", "Bournemouth", 400, true, 400, verified, viewing, 6, "", signals)
        val scam = ScamRiskScorer.assess(room(
            ScamSignals(0.45, true, false, true, true, true, true, true),
            verified = false, viewing = false))
        val normal = ScamRiskScorer.assess(room(
            ScamSignals(0.95, false, false, false, false, false, false, false),
            verified = true, viewing = true))
        assertEquals(RiskLevel.VERY_HIGH, scam.level)
        assertEquals(RiskLevel.LOW, normal.level)
        assertTrue(scam.reasonsEn.isNotEmpty() && scam.reasonsUr.isNotEmpty())
    }

    @Test fun `only confirmed halal is displayed as halal`() {
        val confirmed = Place("1", "A", PlaceType.BUTCHER, "X", "Y", 0.0, 0.0,
            HalalStatus.CONFIRMED, HalalEvidence.CERTIFICATION_BODY)
        val rumour = Place("2", "B", PlaceType.RESTAURANT, "X", "Y", 0.0, 0.0,
            HalalStatus.CONFIRMED, HalalEvidence.COMMUNITY_REPORT)
        assertTrue(confirmed.displayAsHalal)
        assertFalse(rumour.displayAsHalal)   // community report alone never upgrades
    }

    @Test fun `expiry warnings start 90 days out`() {
        assertEquals(ExpiryState.OK, DocumentExpiryMonitor.stateFor(120))
        assertEquals(ExpiryState.DUE_SOON, DocumentExpiryMonitor.stateFor(60))
        assertEquals(ExpiryState.URGENT, DocumentExpiryMonitor.stateFor(10))
        assertEquals(ExpiryState.EXPIRED, DocumentExpiryMonitor.stateFor(-1))
    }

    @Test fun `cost calculator totals and wage are sane`() {
        val cost = CostOfLivingCalculator.estimate("Bournemouth", billsIncluded = true)
        assertEquals(cost.rent + cost.food + cost.transport + cost.phone + cost.other, cost.total)
        val wage = CostOfLivingCalculator.requiredHourlyWage(cost.total)
        assertTrue(wage in 8.0..20.0)
    }

    @Test fun `prayer times are ordered through the day`() {
        val t = PrayerTimeCalculator.calculate(50.7195, -1.8808, 20_000L, 0.0)
        assertTrue(t.fajr < t.sunrise && t.sunrise < t.dhuhr)
        assertTrue(t.dhuhr < t.asr && t.asr < t.maghrib && t.maghrib < t.isha)
    }
}
