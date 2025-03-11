/* While this template provides a good starting point for using Wear Compose, you can always
 * take a look at https://github.com/android/wear-os-samples/tree/main/ComposeStarter to find the
 * most up to date changes to the libraries and their usages.
 */

package com.roko.wear.app.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.wear.compose.material3.AppScaffold
import com.roko.core.notification.ActiveRunService
import com.roko.core.presentation.designsystem_wear.RunstrackerWearTheme
import com.roko.wear.run.presentation.TrackerScreenRoot

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()

        super.onCreate(savedInstanceState)

        setTheme(android.R.style.Theme_DeviceDefault)

        setContent {
            RunstrackerWearTheme {
                AppScaffold {
                    TrackerScreenRoot(
                        onServiceToggle = { shouldStartRunning ->
                            if (shouldStartRunning) {
                                startService(
                                    ActiveRunService.createStartIntent(
                                        applicationContext, MainActivity::class.java
                                    )
                                )
                            } else {
                                startService(
                                    ActiveRunService.createStopIntent(applicationContext)
                                )
                            }

                        }
                    )
                }
            }

        }
    }
}