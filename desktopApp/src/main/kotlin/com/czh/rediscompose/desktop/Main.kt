package com.czh.rediscompose.desktop

import androidx.compose.runtime.remember
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.application
import com.czh.rediscompose.app.AppInfo
import com.czh.rediscompose.app.RedisComposeApp
import com.czh.rediscompose.createDesktopAppContainer
import java.awt.Dimension

fun main() {
    // Unpackaged macOS launches (IDE / ./gradlew run) otherwise show the main class name in the app menu.
    System.setProperty("apple.awt.application.name", AppInfo.NAME)

    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = AppInfo.NAME,
            state = WindowState(size = DpSize(1440.dp, 900.dp)),
        ) {
            window.minimumSize = Dimension(1120, 720)
            val container = remember { createDesktopAppContainer() }
            RedisComposeApp(container)
        }
    }
}
