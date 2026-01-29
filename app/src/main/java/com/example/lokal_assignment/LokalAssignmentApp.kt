package com.example.lokal_assignment

import android.app.Application
import android.util.Log
import timber.log.Timber
import com.example.lokal_assignment.analytics.ReleaseTree


class LokalAssignmentApp: Application() {
    override fun onCreate() {
        super.onCreate()


        initTimber()

        Timber.e("Timber planted")
    }

    private fun initTimber() {
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        } else {
            Timber.plant(ReleaseTree())
        }
    }
}