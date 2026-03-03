package com.example.a14zad

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
@Composable
fun CompassComposable(
    azimuth: Float,
    modifier: Modifier = Modifier
) {
    val animatedAzimuth = remember { Animatable(0f) }

    LaunchedEffect(azimuth) {
        animatedAzimuth.animateTo(
            targetValue = -azimuth,
            animationSpec = tween(durationMillis = 180)
        )
    }

    val density = LocalDensity.current
    val sizeDp = 280.dp
    val sizePx = with(density) { sizeDp.toPx() }

    Canvas(
        modifier = modifier.size(sizeDp)
    ) {
        val center = Offset(sizePx / 2, sizePx / 2)
        val radius = sizePx * 0.48f

        // фон круга
        drawCircle(
            color = Color(0xFF1E1E1E),
            radius = radius + 8f,
            center = center
        )
        drawCircle(
            color = Color(0xFF333333),
            radius = radius,
            center = center
        )

        // буква N — всегда наверху
        drawIntoCanvas { canvas ->
            val paint = android.graphics.Paint().apply {
                color = android.graphics.Color.WHITE
                textSize = 80f
                textAlign = android.graphics.Paint.Align.CENTER
                isFakeBoldText = true
            }

            // небольшая коррекция по вертикали, чтобы текст выглядел центрированно
            val textCorrection = (paint.descent() + paint.ascent()) / 2f

            canvas.nativeCanvas.drawText(
                "N",
                center.x,
                center.y - radius * 0.78f - textCorrection,
                paint
            )
        }

        // стрелка
        rotate(animatedAzimuth.value) {
            // красная часть — север
            drawLine(
                color = Color(0xFFE53935),
                start = center,
                end = Offset(center.x, center.y - radius * 0.82f),
                strokeWidth = 24.dp.toPx()
            )
            // серая часть — юг
            drawLine(
                color = Color(0xFF757575),
                start = center,
                end = Offset(center.x, center.y + radius * 0.82f),
                strokeWidth = 24.dp.toPx()
            )
        }
    }
}