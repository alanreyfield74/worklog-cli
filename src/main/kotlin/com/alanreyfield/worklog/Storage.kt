package com.alanreyfield.worklog

import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File

private val json = Json { prettyPrint = true; ignoreUnknownKeys = true }

class Storage(private val file: File) {
    fun load(): List<Session> {
        if (!file.exists()) return emptyList()
        val text = file.readText()
        if (text.isBlank()) return emptyList()
        return json.decodeFromString(text)
    }

    fun save(sessions: List<Session>) {
        file.parentFile?.mkdirs()
        file.writeText(json.encodeToString(sessions))
    }

    companion object {
        fun default(): Storage {
            val home = System.getenv("WORKLOG_HOME") ?: (System.getProperty("user.home") + "/.worklog")
            return Storage(File(home, "sessions.json"))
        }

        fun jsonText(sessions: List<Session>): String = json.encodeToString(sessions)
    }
}
