package com.elkhan.thelogicofmerging.presentation.common;

import android.app.Activity;
import android.os.Bundle;

import androidx.annotation.Nullable;

import com.elkhan.thelogicofmerging.App;

import toothpick.Scope;
import toothpick.Toothpick;
import toothpick.config.Module;

class ActivityScope {

    private static final String KEY_SCOPE_NAME = "ActivityScope.scopeName";

    private String scopeName = null;
    private boolean isScopeClosed = false;
    private Scope toothpickScope = null;

    public void onActivityCreate(Activity activity, @Nullable Bundle savedState) {
        this.scopeName = scopeName(activity, savedState);
    }

    public void onActivitySaveState(Bundle outState) {
        outState.putString(KEY_SCOPE_NAME, scopeName);
    }

    public void onActivityDestroy(Activity activity) {
        if (activity.isFinishing()) {
            isScopeClosed = true;
            toothpickScope = null;
            Toothpick.closeScope(scopeName);
        }
    }

    public Scope toothpickScope() {
        if (scopeName == null) {
            throw new IllegalStateException("Variable scopeName isn't initialized!"
                + " It seems you call toothpickScope() before onActivityCreate()");
        }
        if (isScopeClosed) {
            throw new IllegalStateException("Scope is already closed!"
                + " It seems you call toothpickScope() after onActivityDestroy()");
        }
        if (toothpickScope == null) {
            toothpickScope = Toothpick.openScopes(App.instance, scopeName);
        }
        return toothpickScope;
    }

    public void installModules(Module... modules) {
        Scope scope = toothpickScope();
        scope.installModules(modules);
    }

    private static String scopeName(Activity activity, @Nullable Bundle savedActivityState) {
        if (savedActivityState == null) {
            return generateScopeName(activity);
        } else if (savedActivityState.containsKey(KEY_SCOPE_NAME)) {
            return savedActivityState.getString(KEY_SCOPE_NAME);
        } else {
            throw new IllegalStateException("Scope name was not found in saved state!"
                + " It seems you forget to call onActivitySaveState()");
        }
    }

    private static String generateScopeName(Activity activity) {
        return activity.getClass().getName() + "-" + activity.hashCode();
    }
}
