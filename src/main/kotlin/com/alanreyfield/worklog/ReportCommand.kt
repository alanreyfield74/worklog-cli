package com.alanreyfield.worklog

import com.github.ajalt.clikt.core.CliktCommand
import com.github.ajalt.clikt.parameters.options.option

class ReportCommand : CliktCommand(name = "report") {
    private val tagFilter by option("--tag", help = "Only show sessions with this tag")

    override fun run() {
        val storage = Storage.default()
        val sessions = storage.load().filter { tagFilter == null || tagFilter in it.tags }
        if (sessions.isEmpty()) {
            echo("No sessions recorded yet.")
            return
        }
        var total = 0L
        for (s in sessions) {
            val status = if (s.isRunning) "running" else "done"
            echo("${s.task.padEnd(20)} ${s.durationSeconds}s  [$status] tags=${s.tags.joinToString(",")}")
            total += s.durationSeconds
        }
        echo("---")
        echo("Toatl: ${total}s across ${sessions.size} session(s)")
    }
}
