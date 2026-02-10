package com.alanreyfield.worklog

import com.github.ajalt.clikt.core.CliktCommand

class ReportCommand : CliktCommand(name = "report") {
    override fun run() {
        val storage = Storage.default()
        val sessions = storage.load()
        if (sessions.isEmpty()) {
            echo("No sessions recorded yet.")
            return
        }
        var total = 0L
        for (s in sessions) {
            val status = if (s.isRunning) "running" else "done"
            echo("${s.task.padEnd(20)} ${s.durationSeconds}s  [$status]")
            total += s.durationSeconds
        }
        echo("---")
        echo("Toatl: ${total}s across ${sessions.size} session(s)")
    }
}
