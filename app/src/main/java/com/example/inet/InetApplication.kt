package com.example.inet

import android.app.Activity
import android.app.Application
import android.os.Bundle
import com.example.inet.util.SystemUiHelper

class InetApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        registerActivityLifecycleCallbacks(object : ActivityLifecycleCallbacks {
            override fun onActivityResumed(activity: Activity) {
                SystemUiHelper.hideNavigationBar(activity.window)
            }

            override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {
                SystemUiHelper.hideNavigationBar(activity.window)
            }

            override fun onActivityStarted(activity: Activity) = Unit
            override fun onActivityPaused(activity: Activity) = Unit
            override fun onActivityStopped(activity: Activity) = Unit
            override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) = Unit
            override fun onActivityDestroyed(activity: Activity) = Unit
        })
    }
}
