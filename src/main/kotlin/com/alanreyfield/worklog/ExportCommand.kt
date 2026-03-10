package com.alanreyfield.worklog

import com.github.ajalt.clikt.core.CliktCommand
import com.github.ajalt.clikt.parameters.options.default
import com.github.ajalt.clikt.parameters.options.option
import com.github.ajalt.clikt.parameters.options.required
import java.io.File

class ExportCommand : CliktCommand(name = "export") {
    private val format by option("--format", help = "Export format: csv or json").default("csv")
    private val out by option("--out", help = "Output file path").required()

    override fun run() {
        val storage = Storage.default()
        val sessions = storage.load()
        val file = File(out)
        when (format) {
            "csv" -> file.writeText(CsvFormatter.format(sessions))
            else -> {
                echo("Unknown format '$format', use csv or json")
                return
            }
        }
        echo("Exported ${sessions.size} session(s) to $out")
    }
}
