package com.example.tilezen.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path

@Composable
fun ScenicBackground() {
    Canvas(modifier = Modifier.fillMaxSize()) {
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color(0xFF1B4332),
                    Color(0xFF2D6A4F),
                    Color(0xFF74C69D),
                    Color(0xFFD8F3DC)
                )
            )
        )
        drawCircle(
            color = Color(0xFFFFF3B0).copy(alpha = 0.25f),
            radius = size.width * 0.22f,
            center = Offset(size.width * 0.78f, size.height * 0.18f)
        )
        val backRidge = Path().apply {
            moveTo(0f, size.height * 0.58f)
            lineTo(size.width * 0.35f, size.height * 0.42f)
            lineTo(size.width * 0.72f, size.height * 0.54f)
            lineTo(size.width, size.height * 0.45f)
            lineTo(size.width, size.height)
            lineTo(0f, size.height)
            close()
        }
        drawPath(backRidge, color = Color(0xFF2D6A4F).copy(alpha = 0.45f))

        val frontRidge = Path().apply {
            moveTo(0f, size.height * 0.72f)
            lineTo(size.width * 0.55f, size.height * 0.58f)
            lineTo(size.width, size.height * 0.68f)
            lineTo(size.width, size.height)
            lineTo(0f, size.height)
            close()
        }
        drawPath(frontRidge, color = Color(0xFF1B4332).copy(alpha = 0.6f))
    }
}
