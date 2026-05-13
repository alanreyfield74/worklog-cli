package com.alanreyfield.worklog.plugin

import java.util.ServiceLoader

object PluginLoader {
    fun loadAll(): List<WorklogPlugin> = ServiceLoader.load(WorklogPlugin::class.java).toList()
}
