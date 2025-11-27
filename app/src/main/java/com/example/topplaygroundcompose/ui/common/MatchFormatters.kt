package com.example.topplaygroundcompose.ui.common

import androidx.annotation.StringRes
import com.example.topplaygroundcompose.R
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.concurrent.TimeUnit

private val dateFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("dd MMM HH:mm")

fun formatDuration(durationSeconds: Int): String {
    val totalSeconds = durationSeconds.coerceAtLeast(0)
    val minutes = TimeUnit.SECONDS.toMinutes(totalSeconds.toLong())
    val seconds = totalSeconds - TimeUnit.MINUTES.toSeconds(minutes)
    return "%02d:%02d".format(minutes, seconds)
}

fun formatStartTime(startTimeEpochSeconds: Long): String {
    val instant = Instant.ofEpochSecond(startTimeEpochSeconds)
    return dateFormatter.format(instant.atZone(ZoneId.systemDefault()))
}

fun formatScore(
    radiantScore: Int?,
    direScore: Int?,
    placeholder: String
): String {
    val radiant = radiantScore?.toString() ?: placeholder
    val dire = direScore?.toString() ?: placeholder
    return "$radiant : $dire"
}

@StringRes
fun winnerTextRes(radiantWin: Boolean?): Int {
    return when (radiantWin) {
        true -> R.string.match_result_radiant
        false -> R.string.match_result_dire
        null -> R.string.match_result_unknown
    }
}

