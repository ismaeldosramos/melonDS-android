package me.magnum.melonds.extensions

import android.app.Activity
import android.content.pm.ActivityInfo
import me.magnum.melonds.domain.model.layout.LayoutConfiguration

/**
 * Requests the best activity orientation that satisfies the given [layoutOrientation].
 *
 * @return True if a change in [Activity.getRequestedOrientation] has been made, false otherwise.
 */
fun Activity.setLayoutOrientation(layoutOrientation: LayoutConfiguration.LayoutOrientation): Boolean {
    val desiredSystemOrientation = when(layoutOrientation) {
        // Follow the physical orientation of the device (sensor), regardless of the system's rotation lock. This prevents the
        // emulator from always opening in landscape on tablets whose rotation lock is set to landscape.
        LayoutConfiguration.LayoutOrientation.FOLLOW_SYSTEM -> ActivityInfo.SCREEN_ORIENTATION_FULL_SENSOR
        LayoutConfiguration.LayoutOrientation.PORTRAIT -> ActivityInfo.SCREEN_ORIENTATION_SENSOR_PORTRAIT
        LayoutConfiguration.LayoutOrientation.LANDSCAPE -> ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE
    }

    return if (requestedOrientation != desiredSystemOrientation) {
        requestedOrientation = desiredSystemOrientation
        true
    } else {
        false
    }
}
