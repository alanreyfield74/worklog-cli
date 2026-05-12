package com.alanreyfield.worklog.plugin

import com.alanreyfield.worklog.Session

interface WorklogPlugin {
    val name: String
    fun onSessionStopped(session: Session)
}
