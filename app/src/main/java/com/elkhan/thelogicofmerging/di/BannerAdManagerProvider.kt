package com.elkhan.thelogicofmerging.di

import android.content.Context
import com.elshad.bannerad.BannerAdManager
import com.elkhan.thelogicofmerging.BuildConfig
import javax.inject.Inject
import javax.inject.Provider

class BannerAdManagerProvider @Inject constructor(
    private val context: Context
) : Provider<BannerAdManager> {

    override fun get(): BannerAdManager {
        return BannerAdManager(
            context = context,
            adUnitId = BuildConfig.AD_UNIT_ID
        )
    }
}