package com.rahatgul.newinuk.domain

import com.rahatgul.newinuk.data.model.PrayerTimes
import kotlin.math.*

/**
 * Approximate prayer times from latitude/longitude/date using standard solar
 * position maths (Muslim World League angles: Fajr 18°, Isha 17°).
 * Labelled in-app as calculated estimates — mosque timetables remain the
 * authority, and high-latitude UK summers use the angle-based fallback.
 */
object PrayerTimeCalculator {

    fun calculate(latitude: Double, longitude: Double, epochDay: Long,
                  timezoneOffsetHours: Double): PrayerTimes {
        val julian = epochDay + 2440588.0
        val d = julian - 2451545.0
        val g = (357.529 + 0.98560028 * d) % 360.0
        val q = (280.459 + 0.98564736 * d) % 360.0
        val l = (q + 1.915 * sin(rad(g)) + 0.020 * sin(rad(2 * g))) % 360.0
        val e = 23.439 - 0.00000036 * d
        val ra = atan2(cos(rad(e)) * sin(rad(l)), cos(rad(l))) / 15.0
        val decl = asin(sin(rad(e)) * sin(rad(l)))
        val equation = q / 15.0 - mod24(ra)
        val noon = 12.0 + timezoneOffsetHours - longitude / 15.0 - equation

        fun hourAngle(angleDeg: Double): Double? {
            val cosH = (-sin(rad(angleDeg)) - sin(decl) * sin(rad(latitude))) /
                (cos(decl) * cos(rad(latitude)))
            if (cosH < -1.0 || cosH > 1.0) return null
            return acos(cosH) * 12.0 / PI
        }
        val sunriseHa = hourAngle(0.833) ?: 6.0
        val fajrHa = hourAngle(18.0) ?: (sunriseHa + 1.5)   // high-latitude fallback
        val ishaHa = hourAngle(17.0) ?: (sunriseHa + 1.5)
        // Asr (Shafi'i, shadow factor 1)
        val asrAngle = -atan(1.0 / (1.0 + tan(abs(rad(latitude) - decl)))) * 180.0 / PI
        val asrHa = hourAngle(asrAngle) ?: 3.0

        return PrayerTimes(
            fajr = fmt(noon - fajrHa), sunrise = fmt(noon - sunriseHa),
            dhuhr = fmt(noon + 0.05), asr = fmt(noon + asrHa),
            maghrib = fmt(noon + sunriseHa), isha = fmt(noon + ishaHa),
            methodName = "Calculated (MWL angles) — check your mosque timetable"
        )
    }

    private fun rad(deg: Double) = deg * PI / 180.0
    private fun mod24(v: Double) = ((v % 24.0) + 24.0) % 24.0
    private fun fmt(hours: Double): String {
        val t = mod24(hours); val h = t.toInt(); val m = ((t - h) * 60).roundToInt()
        return if (m == 60) "%02d:00".format((h + 1) % 24) else "%02d:%02d".format(h, m)
    }
}
