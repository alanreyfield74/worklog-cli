package com.alanreyfield.worklog

import kotlinx.serialization.Serializable

@Serializable
data class Session(
    val task: String,
    val startEpochSeconds: Long,
    val endEpochSeconds: Long? = null,
    val tags: List<String> = emptyList(),
) {
    val isRunning: Boolean get() = endEpochSeconds == null

    val durationSeconds: Long
        get() = (endEpochSeconds ?: System.currentTimeMillis() / 1000) - startEpochSeconds
}
