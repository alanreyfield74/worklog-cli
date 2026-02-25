package com.alanreyfield.worklog

import com.github.ajalt.clikt.core.CliktCommand
import com.github.ajalt.clikt.parameters.arguments.argument

class TagCommand : CliktCommand(name = "tag") {
    private val name by argument(help = "Tag to attach to the current (or most recent) session")

    override fun run() {
        val storage = Storage.default()
        val sessions = storage.load().toMutableList()
        if (sessions.isEmpty()) {
            echo("No sessions recorded yet.")
            return
        }
        val idx = sessions.indexOfFirst { it.isRunning }.takeIf { it != -1 } ?: sessions.lastIndex
        val target = sessions[idx]
        if (name in target.tags) {
            echo("'$name' already tagged on '${target.task}'")
            return
        }
        sessions[idx] = target.copy(tags = target.tags + name)
        storage.save(sessions)
        echo("Tagged '${target.task}' with '$name'")
    }
}
