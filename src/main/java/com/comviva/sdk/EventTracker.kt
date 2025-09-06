package com.comviva.sdk

import android.content.Context
import android.util.Log

object EventTracker {

    fun trackEvent(context: Context, eventName: String, params: Map<String, String> = emptyMap()) {
        val logMessage = "📡 Event: $eventName → $params"
        Log.d("ComvivaSDK", logMessage)

        // TODO: send to server, Firebase, etc.
    }
}
