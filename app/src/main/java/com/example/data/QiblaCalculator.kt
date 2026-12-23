package com.example.data

object QiblaCalculator {
    const val MECCA_LATITUDE = 21.4225241
    const val MECCA_LONGITUDE = 39.8261818

    fun calculateQiblaDirection(latitude: Double, longitude: Double): Double {
        val latRad = latitude * Math.PI / 180.0
        val lngRad = longitude * Math.PI / 180.0
        val meccaLatRad = MECCA_LATITUDE * Math.PI / 180.0
        val meccaLngRad = MECCA_LONGITUDE * Math.PI / 180.0
        val dLng = meccaLngRad - lngRad
        val y = Math.sin(dLng) * Math.cos(meccaLatRad)
        val x = Math.cos(latRad) * Math.sin(meccaLatRad) - Math.sin(latRad) * Math.cos(meccaLatRad) * Math.cos(dLng)
        var bearing = Math.atan2(y, x) * 180.0 / Math.PI
        bearing = (bearing + 360.0) % 360.0
        return bearing
    }
}
