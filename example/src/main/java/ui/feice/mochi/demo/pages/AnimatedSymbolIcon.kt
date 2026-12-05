// Copyright 2026, mochi-compose contributors
// SPDX-License-Identifier: Apache-2.0

package ui.feice.mochi.demo.pages

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import kotlin.math.PI
import kotlin.math.sin
import ui.feice.mochi.anim.mochiReduceMotion
import ui.feice.mochi.icons.MochiIconStyle
import ui.feice.mochi.icons.MochiIonicon

private val Weather = mapOf(
    "water" to "rain", "rainy" to "rain", "snow" to "snow", "sunny" to "sunny",
    "cloud" to "cloudy", "cloudy" to "cloudy", "partly-sunny" to "partly",
    "cloudy-night" to "partly_night", "thunderstorm" to "thunder", "moon" to "night",
)

private val Motion = mapOf(
    "sync" to "rotate", "refresh" to "rotate", "reload" to "rotate", "disc" to "rotate",
    "aperture" to "rotate", "settings" to "rotate", "cog" to "rotate", "compass" to "needle",
    "hourglass" to "flip", "time" to "clock", "timer" to "clock", "stopwatch" to "clock",
    "notifications" to "ring", "alarm" to "ring", "musical-notes" to "music", "musical-note" to "music",
    "heart" to "beat", "pulse" to "reveal", "fitness" to "beat",
    "wifi" to "signal", "cellular" to "signal", "radio" to "signal", "radio-button-on" to "blink",
    "battery-full" to "battery", "battery-half" to "battery", "battery-dead" to "battery",
    "battery-charging" to "battery",
    "volume-high" to "volume", "volume-medium" to "volume", "volume-low" to "volume",
    "volume-mute" to "volume", "volume-off" to "volume",
    "mic" to "microphone", "mic-off" to "microphone",
    "lock-closed" to "lock", "lock-open" to "lock", "eye" to "eye", "eye-off" to "eye",
    "play" to "play", "pause" to "play", "play-circle" to "playCircle", "pause-circle" to "playCircle",
    "recording" to "blink", "flash" to "flash", "flashlight" to "flash", "flame" to "flame",
    "star" to "sparkle", "sparkles" to "sparkle", "bulb" to "flash", "power" to "flash",
    "scan" to "reveal", "qr-code" to "reveal", "download" to "download", "cloud-download" to "download",
    "cloud-upload" to "upload", "arrow-down" to "download", "arrow-up" to "upload",
    "paper-plane" to "flight", "send" to "flight", "airplane" to "flight", "rocket" to "flight",
)

internal fun hasAnimatedSymbol(name: String): Boolean = name in Weather || name in Motion

/** Demo animations for Ionicons; no Apple assets are required. */
@Composable
internal fun AnimatedSymbolIcon(
    name: String,
    style: MochiIconStyle,
    tint: Color,
    iconSize: Dp,
    modifier: Modifier = Modifier,
) {
    val weather = Weather[name]
    if (weather != null) {
        AnimatedWeatherIcon(weather, iconSize, tint, modifier)
        return
    }
    val kind = Motion[name]
    val duration = when (kind) {
        "battery" -> 2600
        "rotate", "clock" -> 4200
        "ring", "beat" -> 1400
        else -> 2100
    }
    val reduced = mochiReduceMotion()
    val phase = if (!reduced && kind != null) {
        rememberInfiniteTransition(label = "symbol").animateFloat(
            0f, 1f, infiniteRepeatable(tween(duration, easing = LinearEasing)), label = name,
        )
    } else null
    val displayedName by remember(name, kind, phase) {
        derivedStateOf {
            val p = phase?.value
            if (p == null) {
                name
            } else {
                when (kind) {
                    "battery" -> listOf("battery-dead", "battery-half", "battery-full", "battery-charging")[(p * 4).toInt().coerceIn(0, 3)]
                    "volume" -> listOf("volume-off", "volume-low", "volume-medium", "volume-high")[(p * 4).toInt().coerceIn(0, 3)]
                    "microphone" -> if (p < 0.5f) "mic" else "mic-off"
                    "lock" -> if (p < 0.5f) "lock-closed" else "lock-open"
                    "eye" -> if (p < 0.75f) "eye" else "eye-off"
                    "play" -> if (p < 0.5f) "play" else "pause"
                    "playCircle" -> if (p < 0.5f) "play-circle" else "pause-circle"
                    else -> name
                }
            }
        }
    }
    MochiIonicon(
        displayedName,
        modifier
            .graphicsLayer {
                val p = phase?.value
                if (p != null) {
                    val wave = sin(p * 2.0 * PI).toFloat()
                    when (kind) {
                        "rotate" -> rotationZ = p * 360f
                        "needle" -> rotationZ = wave * 22f
                        "clock" -> rotationZ = p * 360f
                        "flip" -> rotationZ = if (p < 0.7f) 0f else ((p - 0.7f) / 0.3f) * 180f
                        "ring" -> rotationZ = sin(p * 8.0 * PI).toFloat() * 14f * (1f - p)
                        "music" -> rotationZ = wave * 10f
                        "beat" -> {
                            val beat = maxOf(0f, sin(p * 4.0 * PI).toFloat())
                            scaleX = 1f + beat * 0.16f
                            scaleY = scaleX
                        }
                        "blink" -> alpha = 0.45f + 0.55f * (wave + 1f) / 2f
                        "flash" -> alpha = 0.65f + 0.35f * (wave + 1f) / 2f
                        "flame" -> {
                            scaleX = 0.96f + 0.04f * wave
                            scaleY = 1f + 0.08f * wave
                        }
                        "sparkle" -> {
                            alpha = 0.65f + 0.35f * (wave + 1f) / 2f
                            rotationZ = wave * 12f
                        }
                        "flight" -> rotationZ = wave * 8f
                    }
                }
            }
            .drawWithContent {
                val p = phase?.value
                when {
                    p == null -> drawContent()
                    kind == "signal" -> {
                        val visible = 0.35f + 0.65f * ((p * 4).toInt().coerceIn(0, 3) / 3f)
                        clipRect(top = size.height * (1f - visible)) { this@drawWithContent.drawContent() }
                    }
                    kind == "reveal" -> {
                        val visible = 0.35f + 0.65f * (1f - kotlin.math.abs(p * 2f - 1f))
                        clipRect(right = size.width * visible) { this@drawWithContent.drawContent() }
                    }
                    kind == "download" || kind == "upload" -> {
                        val visible = 0.35f + 0.65f * (1f - kotlin.math.abs(p * 2f - 1f))
                        if (kind == "download") {
                            clipRect(bottom = size.height * visible) { this@drawWithContent.drawContent() }
                        } else {
                            clipRect(top = size.height * (1f - visible)) { this@drawWithContent.drawContent() }
                        }
                    }
                    else -> drawContent()
                }
            },
        style = style,
        tint = tint,
        size = iconSize,
    )
}

internal fun animatedSymbolSample(name: String): String =
    "AnimatedSymbolIcon(\"$name\", MochiIconStyle.Filled, tint, 76.dp)"
