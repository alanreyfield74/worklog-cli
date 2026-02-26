package com.alanreyfield.worklog

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class SessionTest {
    @Test
    fun `running session has no end time`() {
        val session = Session(task = "writing", startEpochSeconds = 1000)
        assertTrue(session.isRunning)
    }

    @Test
    fun `finished session duration is end minus start`() {
        val session = Session(task = "writing", startEpochSeconds = 1000, endEpochSeconds = 1500)
        assertEquals(500L, session.durationSeconds)
    }

    @Test
    fun `default tags are empty`() {
        val session = Session(task = "writing", startEpochSeconds = 1000)
        assertTrue(session.tags.isEmpty())
    }
}
