package com.example.dvtandroidassessment.utils

import java.time.Instant
import java.time.ZoneId
import java.time.format.TextStyle
import java.util.Locale

fun Double.roundTo2Decimal() = this.toString().substring(0, 5).toDouble()

fun Long.toDayOfTheWeek(): String {
    val instant = Instant.ofEpochSecond(this)
    val zonedDateTime = instant.atZone(ZoneId.of("UTC"))
    return zonedDateTime.dayOfWeek.getDisplayName(TextStyle.FULL, Locale.getDefault())
}