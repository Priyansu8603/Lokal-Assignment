package com.example.lokal_assignment.analytics

import android.util.Log
import timber.log.Timber

class ReleaseTree : Timber.Tree() {

    override fun log(
        priority: Int,
        tag: String?,
        message: String,
        t: Throwable?
    ) {
        if (priority == Log.VERBOSE || priority == Log.DEBUG) return

        Log.println(priority, tag, message)

        t?.let {
            Log.println(priority, tag, it.stackTraceToString())
        }
    }
}