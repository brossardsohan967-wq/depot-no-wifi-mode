package com.example.depot.sync

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("depot-no-wifi-mode", "engine ready=$ok ($message)") }
    }
}
