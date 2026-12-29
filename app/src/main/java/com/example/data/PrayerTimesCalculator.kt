package com.example.data

import java.util.Arrays
import java.util.Calendar
import java.util.TimeZone

object PrayerTimesCalculator {

    enum class AsrJuristic(val shadowFactor: Int) {
        STANDARD(1),
        HANAFI(2)
    }

    enum class CalculationMethod(val fajrAngle: Double, val ishaAngle: Double) {
        MWL(18.0, 17.0),
        ISNA(15.0, 15.0),
        EGYPT(19.5, 17.5),
        UMM_AL_QURA(18.5, 90.0),
        KARACHI(18.0, 18.0)
    }

    data class PrayerTimes(
        val fajr: String,
        val sunrise: String,
        val dhuhr: String,
        val asr: String,
        val maghrib: String,
        val isha: String
    )

    fun calculateTimes(
        latitude: Double,
        longitude: Double,
        timezoneOffset: Double = TimeZone.getDefault().rawOffset.toDouble() / 3600000.0,
        calendar: Calendar = Calendar.getInstance(),
        method: CalculationMethod = CalculationMethod.MWL,
        asrJuristic: AsrJuristic = AsrJuristic.STANDARD
    ): PrayerTimes {
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH) + 1
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val jd = julianDate(year, month, day)
        val d = jd - 2451545.0
        val g = fixAngle(357.529 + 0.98560028 * d)
        val q = fixAngle(280.459 + 0.98564736 * d)
        val l = fixAngle(q + 1.915 * Math.sin(r(g)) + 0.02 * Math.sin(r(2 * g)))
        val e = 23.439 - 3.6E-7 * d
        val dec = ddeg(Math.asin(Math.sin(r(e)) * Math.sin(r(l))))
        val ra = fixHour(ddeg(Math.atan2(Math.cos(r(e)) * Math.sin(r(l)), Math.cos(r(l)))) / 15.0)
        var eqt = q / 15.0 - ra
        while (eqt > 12.0) eqt -= 24.0
        while (eqt < -12.0) eqt += 24.0
        val noon = fixHour(12.0 - longitude / 15.0 + timezoneOffset - eqt)

        val sunriseAngle = 0.833
        val sunriseHour = noon - tHour(sunriseAngle, latitude, dec, true)
        val sunsetHour = noon + tHour(sunriseAngle, latitude, dec, true)

        val fajrHour = noon - tHour(method.fajrAngle, latitude, dec, true)
        val ishaHour = if (method == CalculationMethod.UMM_AL_QURA) {
            sunsetHour + 1.5
        } else {
            noon + tHour(method.ishaAngle, latitude, dec, true)
        }

        val asrAngle = ddeg(Math.atan(1.0 / (asrJuristic.shadowFactor.toDouble() + Math.tan(r(Math.abs(latitude - dec))))))
        val asrHour = noon + tHour(asrAngle, latitude, dec, false)
        val maghribHour = sunsetHour

        return PrayerTimes(
            fajr = formatTime(fajrHour),
            sunrise = formatTime(sunriseHour),
            dhuhr = formatTime(noon),
            asr = formatTime(asrHour),
            maghrib = formatTime(maghribHour),
            isha = formatTime(ishaHour)
        )
    }

    private fun julianDate(year: Int, month: Int, day: Int): Double {
        var y = year
        var m = month
        if (m <= 2) {
            y--
            m += 12
        }
        val a = Math.floor(y.toDouble() / 100.0)
        val b = 2.0 - a + Math.floor(a / 4.0)
        return Math.floor(365.25 * (y + 4716)) + Math.floor(30.6001 * (m + 1)) + day.toDouble() + b - 1524.5
    }

    private fun tHour(angle: Double, latitude: Double, declination: Double, isBelowHorizon: Boolean): Double {
        val latRad = r(latitude)
        val decRad = r(declination)
        val altitudeRad = if (isBelowHorizon) -r(angle) else r(angle)
        val cosH = (Math.sin(altitudeRad) - Math.sin(latRad) * Math.sin(decRad)) / (Math.cos(latRad) * Math.cos(decRad))
        if (cosH > 1.0) return 0.0
        if (cosH < -1.0) return 12.0
        return ddeg(Math.acos(cosH)) / 15.0
    }

    private fun r(deg: Double): Double = deg * Math.PI / 180.0
    private fun ddeg(rad: Double): Double = rad * 180.0 / Math.PI

    private fun fixAngle(angle: Double): Double {
        var a = angle % 360.0
        if (a < 0.0) a += 360.0
        return a
    }

    private fun fixHour(hour: Double): Double {
        var h = hour % 24.0
        if (h < 0.0) h += 24.0
        return h
    }

    private fun formatTime(hour: Double): String {
        val h = fixHour(hour)
        val minutes = Math.rint((h - Math.floor(h)) * 60.0).toInt()
        val finalHour = if (minutes == 60) Math.floor(h).toInt() + 1 else Math.floor(h).toInt()
        val finalMinutes = if (minutes == 60) 0 else minutes
        return String.format(java.util.Locale.US, "%02d:%02d", finalHour % 24, finalMinutes)
    }
}
