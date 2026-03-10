package com.alanreyfield.worklog

object CsvFormatter {
    fun format(sessions: List<Session>): String {
        val header = "task,start,end,duration_seconds,tags"
        val rows = sessions.map { s ->
            listOf(
                s.task,
                s.startEpochSeconds.toString(),
                (s.endEpochSeconds?.toString() ?: ""),
                s.durationSeconds.toString(),
                s.tags.joinToString(";"),
            ).joinToString(",") { field -> if (field.contains(",")) "\"$field\"" else field }
        }
        return (listOf(header) + rows).joinToString("\n") + "\n"
    }
}
