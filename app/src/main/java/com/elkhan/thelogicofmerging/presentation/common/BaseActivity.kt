package com.elkhan.thelogicofmerging.presentation.common

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import toothpick.Scope
import toothpick.config.Module

abstract class BaseActivity : AppCompatActivity() {

    private val activityScope = ActivityScope()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        activityScope.onActivityCreate(this, savedInstanceState)
    }

    override fun onDestroy() {
        super.onDestroy()
        activityScope.onActivityDestroy(this)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        activityScope.onActivitySaveState(outState)
    }

    fun activityScope(): Scope {
        return activityScope.toothpickScope()
    }

    fun installScopeModules(vararg modules: Module) {
        activityScope.installModules(*modules)
    }
}