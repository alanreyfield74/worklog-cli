package com.alanreyfield.worklog

import kotlin.test.Test
import kotlin.test.assertEquals

class CsvFormatterTest {
    @Test
    fun `formats sessions with a header row`() {
        val sessions = listOf(
            Session(task = "reading", startEpochSeconds = 100, endEpochSeconds = 160, tags = listOf("personal")),
        )
        val csv = CsvFormatter.format(sessions)
        val lines = csv.trim().lines()

        assertEquals("task,start,end,duration_seconds,tags", lines[0])
        assertEquals("reading,100,160,60,personal", lines[1])
    }

    @Test
    fun `quotes fields containing commas`() {
        val sessions = listOf(
            Session(task = "urgent, client work", startEpochSeconds = 100, endEpochSeconds = 160),
        )
        val csv = CsvFormatter.format(sessions)
        val dataLine = csv.trim().lines()[1]

        assertEquals("\"urgent, client work\",100,160,60,", dataLine)
    }
}
