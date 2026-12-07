package com.logicplayground.app

import android.app.Application

class LogicPlaygroundApp : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}