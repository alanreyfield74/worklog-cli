package com.alanreyfield.worklog

import com.github.ajalt.clikt.core.CliktCommand

class StopCommand : CliktCommand(name = "stop") {
    override fun run() {
        val storage = Storage.default()
        val sessions = storage.load().toMutableList()
        val idx = sessions.indexOfFirst { it.isRunning }
        if (idx == -1) {
            echo("No session is currently running.")
            return
        }
        val running = sessions[idx]
        val stopped = running.copy(endEpochSeconds = System.currentTimeMillis() / 1000)
        sessions[idx] = stopped
        storage.save(sessions)
        echo("Stopped tracking '${stopped.task}' (${stopped.durationSeconds}s)")
    }
}
