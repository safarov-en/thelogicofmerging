package com.elkhan.thelogicofmerging

import android.app.Application
import android.content.Context
import com.elkhan.thelogicofmerging.di.AppModule
import com.elkhan.thelogicofmerging.di.PresentationModule
import com.yandex.mobile.ads.common.YandexAds
import toothpick.Scope
import toothpick.Toothpick
import toothpick.configuration.ConfigurationHolder

class App : Application() {

    companion object {

        lateinit var instance: App
    }

    private lateinit var scope: Scope

    override fun attachBaseContext(base: Context?) {
        super.attachBaseContext(base)
        instance = this
        openAppScope()
    }

    override fun onCreate() {
        super.onCreate()
        initAd()
    }

    private fun openAppScope() {
        ConfigurationHolder.configuration.allowMultipleRootScopes()
        scope = Toothpick.openScope(this).apply {
            installModules(
                AppModule(this@App),
                PresentationModule()
            )
        }
    }

    private fun initAd() {
        YandexAds.initialize(this) { }
    }
}