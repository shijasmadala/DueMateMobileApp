package com.duemate.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun DueMateMark(
    modifier: Modifier = Modifier,
    containerColor: Color,
    iconColor: Color,
    size: Dp = 72.dp,
    cornerRadius: Dp = 18.dp,
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(cornerRadius))
            .background(containerColor),
        contentAlignment = Alignment.Center,
    ) {
        DocumentIcon(
            color = iconColor,
            modifier = Modifier.size(size * 0.46f),
        )
    }
}

@Composable
fun DocumentIcon(
    color: Color,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier) {
        val stroke = Stroke(
            width = size.minDimension * 0.07f,
            cap = StrokeCap.Round,
            join = StrokeJoin.Round,
        )
        val left = size.width * 0.16f
        val top = size.height * 0.08f
        val right = size.width * 0.84f
        val bottom = size.height * 0.92f
        val fold = size.width * 0.28f
        val path = Path().apply {
            moveTo(left, top)
            lineTo(right - fold, top)
            lineTo(right, top + fold)
            lineTo(right, bottom)
            lineTo(left, bottom)
            close()
        }
        drawPath(path, color, style = stroke)
        drawLine(color, Offset(right - fold, top), Offset(right - fold, top + fold), stroke.width, StrokeCap.Round)
        drawLine(color, Offset(right - fold, top + fold), Offset(right, top + fold), stroke.width, StrokeCap.Round)
        val lineStart = size.width * 0.32f
        val lineEnd = size.width * 0.68f
        listOf(0.48f, 0.62f, 0.76f).forEach { fraction ->
            val y = size.height * fraction
            drawLine(color, Offset(lineStart, y), Offset(lineEnd, y), stroke.width * 0.85f, StrokeCap.Round)
        }
    }
}
