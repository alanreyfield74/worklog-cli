package com.alanreyfield.worklog

import com.github.ajalt.clikt.core.CliktCommand
import com.github.ajalt.clikt.parameters.arguments.argument
import com.github.ajalt.clikt.parameters.options.convert
import com.github.ajalt.clikt.parameters.options.default
import com.github.ajalt.clikt.parameters.options.option

class StartCommand : CliktCommand(name = "start") {
    private val task by argument(help = "Name of the task to start tracking")
    private val tags by option("--tags", help = "Comma-separated tags")
        .convert { it.split(",").map(String::trim).filter(String::isNotEmpty) }
        .default(emptyList())

    override fun run() {
        val storage = Storage.default()
        val sessions = storage.load().toMutableList()
        if (sessions.any { it.isRunning }) {
            echo("A session is already running. Stop it first with 'worklog stop'.")
            return
        }
        sessions.add(Session(task = task, startEpochSeconds = System.currentTimeMillis() / 1000, tags = tags))
        storage.save(sessions)
        echo("Started tracking '$task'")
    }
}
