package com.alanreyfield.worklog

import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals

class StorageTest {
    @Test
    fun `round trips sessions through disk`() {
        val tempFile = File.createTempFile("worklog-test", ".json")
        tempFile.deleteOnExit()
        val storage = Storage(tempFile)

        val sessions = listOf(
            Session(task = "reading", startEpochSeconds = 100, endEpochSeconds = 200, tags = listOf("personal")),
            Session(task = "coding", startEpochSeconds = 300),
        )
        storage.save(sessions)

        val loaded = storage.load()
        assertEquals(sessions, loaded)
    }
}
