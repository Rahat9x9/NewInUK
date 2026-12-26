package com.rahatgul.newinuk.domain

import com.rahatgul.newinuk.data.model.CostBreakdown

/**
 * Honest monthly budgeting for a newcomer: what a room really costs once
 * council tax, bills, food and transport are added, and what hourly wage
 * that requires. Prevents the common trap of taking a room that looks
 * affordable on rent alone.
 */
object CostOfLivingCalculator {

    /** Typical single-room monthly estimates by city (GBP), labelled as estimates in UI. */
    fun estimate(city: String, billsIncluded: Boolean): CostBreakdown {
        val base = when (city.lowercase()) {
            "london" -> CostBreakdown(950, 0, 90, 320, 180, 15, 100)
            "birmingham", "manchester", "leeds" -> CostBreakdown(600, 0, 80, 280, 90, 15, 80)
            "bristol", "bournemouth", "poole" -> CostBreakdown(650, 0, 80, 290, 85, 15, 80)
            "glasgow", "edinburgh" -> CostBreakdown(600, 0, 85, 280, 80, 15, 80)
            else -> CostBreakdown(550, 0, 75, 270, 75, 15, 70)
        }
        return if (billsIncluded) base.copy(utilities = 0) else base
    }

    /** Gross hourly wage needed to cover [monthlyCost] working [hoursPerWeek], rough tax/NI adjusted. */
    fun requiredHourlyWage(monthlyCost: Int, hoursPerWeek: Double = 40.0): Double {
        val monthlyHours = hoursPerWeek * 52.0 / 12.0
        val netNeeded = monthlyCost * 1.15          // savings buffer
        val grossApprox = netNeeded / 0.82          // rough tax + NI at low-mid income
        return grossApprox / monthlyHours
    }

    fun affordability(monthlyCost: Int, monthlyTakeHome: Int): String = when {
        monthlyTakeHome <= 0 -> "Enter your take-home pay to see affordability."
        monthlyCost <= monthlyTakeHome * 0.7 -> "Comfortable: essentials leave room to save."
        monthlyCost <= monthlyTakeHome * 0.9 -> "Tight: essentials use most of your pay."
        else -> "Not affordable on this pay — look for a cheaper room or more hours."
    }
}
