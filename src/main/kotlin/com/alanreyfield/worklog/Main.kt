package com.alanreyfield.worklog

import com.github.ajalt.clikt.core.CliktCommand
import com.github.ajalt.clikt.core.subcommands

class Worklog : CliktCommand() {
    override fun run() = Unit
}

fun main(args: Array<String>) {
    Worklog()
        .subcommands(StartCommand(), StopCommand(), ReportCommand(), TagCommand(), ExportCommand())
        .main(args)
}
