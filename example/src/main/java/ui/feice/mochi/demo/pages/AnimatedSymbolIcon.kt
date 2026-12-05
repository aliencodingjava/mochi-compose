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
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Alignment
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.DrawScope
import kotlin.math.cos
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import kotlin.math.PI
import kotlin.math.sin
import ui.feice.mochi.anim.mochiReduceMotion
import ui.feice.mochi.icons.MochiIconStyle
import ui.feice.mochi.icons.MochiIonicon

private val Weather = mapOf(
    "rainy" to "rain", "snow" to "snow", "sunny" to "sunny",
    "cloud" to "cloudy", "cloudy" to "cloudy", "partly-sunny" to "partly",
    "cloudy-night" to "partly_night", "thunderstorm" to "thunder", "moon" to "night",
)

private val Motion = mapOf(
    "water" to "droplet",
    "sync" to "rotate", "refresh" to "rotate", "reload" to "rotate", "disc" to "rotate",
    "aperture" to "rotate", "settings" to "rotate", "cog" to "rotate", "compass" to "needle",
    "hourglass" to "flip", "time" to "clock", "timer" to "clock", "stopwatch" to "clock",
    "notifications" to "ring", "alarm" to "ring", "musical-notes" to "music", "musical-note" to "music",
    "heart" to "beat", "pulse" to "heartbeat", "fitness" to "beat",
    "wifi" to "wifi", "cellular" to "cellular", "radio" to "radio", "radio-button-on" to "blink",
    "battery-full" to "battery", "battery-half" to "battery", "battery-dead" to "battery",
    "battery-charging" to "battery",
    "volume-high" to "volume", "volume-medium" to "volume", "volume-low" to "volume",
    "volume-mute" to "volume", "volume-off" to "volume",
    "mic" to "microphone", "mic-off" to "microphone",
    "lock-closed" to "lock", "lock-open" to "lock", "eye" to "eye", "eye-off" to "eye",
    "play" to "play", "pause" to "play", "play-circle" to "playCircle", "pause-circle" to "playCircle",
    "recording" to "blink", "flash" to "flash", "flashlight" to "flash", "flame" to "flame",
    "star" to "sparkle", "sparkles" to "sparkle", "bulb" to "flash", "power" to "flash",
    "scan" to "scan", "qr-code" to "scan", "download" to "download", "cloud-download" to "download",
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
    if (kind in setOf("cellular", "wifi", "clock", "needle", "heartbeat")) {
        Canvas(modifier.size(iconSize)) {
            drawSymbolParts(kind.orEmpty(), phase?.value ?: 1f, tint)
        }
        return
    }
    if (kind in setOf("download", "upload", "music", "flame", "scan", "droplet", "radio", "flight")) {
        SymbolPartsPreview(name, kind.orEmpty(), style, tint, iconSize, modifier) { phase?.value ?: 1f }
        return
    }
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
                        "flip" -> rotationZ = if (p < 0.7f) 0f else ((p - 0.7f) / 0.3f) * 180f
                        "ring" -> rotationZ = sin(p * 8.0 * PI).toFloat() * 14f * (1f - p)
                        "beat" -> {
                            val beat = maxOf(0f, sin(p * 4.0 * PI).toFloat())
                            scaleX = 1f + beat * 0.16f
                            scaleY = scaleX
                        }
                        "blink" -> alpha = 0.45f + 0.55f * (wave + 1f) / 2f
                        "flash" -> alpha = 0.65f + 0.35f * (wave + 1f) / 2f
                        "sparkle" -> {
                            alpha = 0.65f + 0.35f * (wave + 1f) / 2f
                        }
                    }
                }
            },
        style = style,
        tint = tint,
        size = iconSize,
    )
}

internal fun animatedSymbolSample(name: String): String =
    "AnimatedSymbolIcon(\"$name\", MochiIconStyle.Filled, tint, 76.dp)"

/** Animate independently visible elements rather than clipping complete glyphs. */
private fun DrawScope.drawSymbolParts(kind: String, phase: Float, tint: Color) {
    val u = size.minDimension
    val cx = size.width / 2f
    val cy = size.height / 2f
    val step = (phase * 5f).toInt().coerceIn(0, 4)
    when (kind) {
        "cellular" -> repeat(4) { index ->
            val h = u * (0.21f + index * 0.14f)
            val x = cx - u * 0.39f + index * u * 0.21f
            val y = cy + u * 0.33f - h
            val level = (phase * 5f - index).coerceIn(0f, 1f)
            drawRoundRect(tint, Offset(x, y), Size(u * 0.15f, h), CornerRadius(u * 0.045f), alpha = 0.18f)
            val height = h * level
            if (height > 0f) {
                drawRoundRect(tint, Offset(x, cy + u * 0.33f - height), Size(u * 0.15f, height), CornerRadius(u * 0.045f))
            }
        }
        "wifi" -> {
            val origin = Offset(cx, cy + u * 0.32f)
            repeat(3) { index ->
                val radius = u * (0.20f + index * 0.18f)
                drawArc(tint, 225f, 90f, false, origin - Offset(radius, radius), Size(radius * 2f, radius * 2f),
                    alpha = if (step > index + 1) 1f else 0.18f, style = Stroke(u * 0.065f, cap = StrokeCap.Round))
            }
            drawCircle(tint, u * 0.05f, origin, alpha = if (step > 0) 1f else 0.18f)
        }
        "clock", "needle" -> {
            val center = Offset(cx, cy)
            drawCircle(tint, u * 0.37f, center, style = Stroke(u * 0.055f))
            if (kind == "clock") {
                repeat(2) { index ->
                    val angle = (phase * if (index == 0) 2.0 * PI else PI / 6.0) - PI / 2.0
                    val length = u * if (index == 0) 0.27f else 0.17f
                    drawLine(tint, center, center + Offset(cos(angle).toFloat() * length, sin(angle).toFloat() * length), u * 0.055f, StrokeCap.Round)
                }
            } else {
                val angle = -PI / 4.0 + sin(phase * 2.0 * PI) * PI / 7.0
                val v = Offset(cos(angle).toFloat() * u * 0.25f, sin(angle).toFloat() * u * 0.25f)
                drawLine(tint, center - v, center + v, u * 0.065f, StrokeCap.Round)
            }
            drawCircle(tint, u * 0.035f, center)
        }
        "heartbeat" -> {
            val points = listOf(0.08f to 0.5f, 0.27f to 0.5f, 0.37f to 0.34f, 0.47f to 0.72f, 0.57f to 0.22f, 0.68f to 0.5f, 0.92f to 0.5f)
            for (i in 0 until points.lastIndex) {
                val a = points[i]
                val b = points[i + 1]
                val alpha = if (phase >= 1f) 1f else 0.35f + 0.65f * (1f - kotlin.math.abs(phase - i / 6f)).coerceIn(0f, 1f)
                drawLine(tint, Offset(a.first * size.width, a.second * size.height), Offset(b.first * size.width, b.second * size.height), u * 0.055f, StrokeCap.Round, alpha)
            }
        }
    }
}

@Composable
private fun SymbolPartsPreview(
    name: String,
    kind: String,
    style: MochiIconStyle,
    tint: Color,
    iconSize: Dp,
    modifier: Modifier = Modifier,
    phase: () -> Float,
) {
    Box(modifier.size(iconSize), contentAlignment = Alignment.Center) {
        when {
            name.startsWith("cloud-") -> {
                MochiIonicon("cloud", Modifier.align(Alignment.TopCenter), style = style, tint = tint, size = iconSize * 0.70f)
                MochiIonicon(if (kind == "upload") "arrow-up" else "arrow-down", Modifier.align(Alignment.BottomCenter).graphicsLayer {
                    val p = phase()
                    val distance = if (kind == "upload") 1f - p else p
                    translationY = if (p >= 1f) 0f else (distance - 0.5f) * size.height * 0.20f
                    alpha = if (p >= 1f) 1f else minOf(1f, 0.55f + p * 5f, 0.55f + (1f - p) * 5f)
                }, style = style, tint = tint, size = iconSize * 0.35f)
            }
            kind == "download" || kind == "upload" -> {
                MochiIonicon(name, Modifier.graphicsLayer {
                    val p = phase()
                    translationY = if (p >= 1f) 0f else (p - 0.5f) * size.height * 0.26f * if (kind == "upload") -1f else 1f
                    alpha = if (p >= 1f) 1f else minOf(1f, 0.55f + p * 5f, 0.55f + (1f - p) * 5f)
                }, style = style, tint = tint, size = iconSize * 0.73f)
            }
            kind == "music" -> {
                MochiIonicon(name, Modifier.align(Alignment.CenterStart), style = style, tint = tint, size = iconSize * 0.66f)
                repeat(2) { index ->
                    MochiIonicon("musical-note", Modifier.align(Alignment.CenterEnd).graphicsLayer {
                        val p = (phase() + index * 0.5f) % 1f
                        translationX = (p - 0.5f) * size.width * 0.35f
                        translationY = -p * size.height * 1.15f
                        alpha = minOf(p * 5f, (1f - p) * 5f, 1f)
                    }, style = style, tint = tint, size = iconSize * 0.25f)
                }
            }
            kind == "flame" -> {
                MochiIonicon("flame", style = style, tint = tint, size = iconSize * 0.76f)
                Canvas(Modifier.matchParentSize()) {
                    repeat(3) { index ->
                        val p = (phase() + index / 3f) % 1f
                        val x = size.width * (0.33f + index * 0.17f + 0.04f * sin(p * PI).toFloat())
                        drawCircle(tint, size.minDimension * 0.023f * (1f - p * 0.5f), Offset(x, size.height * (0.26f - 0.20f * p)), alpha = minOf(p * 5f, (1f - p) * 4f, 1f))
                    }
                }
            }
            kind == "scan" -> {
                MochiIonicon(name, style = style, tint = tint, size = iconSize * 0.83f)
                Canvas(Modifier.matchParentSize()) {
                    val p = phase()
                    val y = size.height * (0.25f + 0.5f * (1f - kotlin.math.abs(p * 2f - 1f)))
                    drawLine(tint, Offset(size.width * 0.25f, y), Offset(size.width * 0.75f, y), size.minDimension * 0.035f, StrokeCap.Round, alpha = 0.55f)
                }
            }
            kind == "radio" -> {
                MochiIonicon(name, style = style, tint = tint, size = iconSize * 0.64f)
                Canvas(Modifier.matchParentSize()) {
                    val p = phase()
                    drawCircle(tint, size.minDimension * (0.32f + p * 0.13f), alpha = (1f - p) * 0.6f, style = Stroke(size.minDimension * 0.025f))
                }
            }
            kind == "flight" -> {
                MochiIonicon(name, Modifier.graphicsLayer {
                    val p = phase()
                    translationX = if (p >= 1f) 0f else (p - 0.5f) * size.width * 0.22f
                    alpha = if (p >= 1f) 1f else minOf(1f, 0.6f + p * 4f, 0.6f + (1f - p) * 4f)
                }, style = style, tint = tint, size = iconSize * 0.74f)
            }
            else -> {
                MochiIonicon("water", Modifier.align(Alignment.TopCenter), style = style, tint = tint, size = iconSize * 0.68f)
                Canvas(Modifier.matchParentSize()) {
                    val p = phase()
                    drawCircle(tint, size.minDimension * 0.04f, Offset(size.width * 0.5f, size.height * (0.70f + 0.23f * p)), alpha = minOf(p * 5f, (1f - p) * 5f, 1f))
                }
            }
        }
    }
}
