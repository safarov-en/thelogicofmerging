package com.elkhan.thelogicofmerging.di

import com.elshad.bannerad.BannerAdManager
import toothpick.config.Module
class PresentationModule : Module() {

    init {
        bind(BannerAdManager::class.java)
            .toProvider(BannerAdManagerProvider::class.java)
    }
}