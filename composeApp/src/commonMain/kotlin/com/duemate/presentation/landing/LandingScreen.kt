package com.duemate.presentation.landing

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Canvas
import com.duemate.presentation.components.DocumentIcon
import com.duemate.presentation.components.DueMateMark
import com.duemate.presentation.theme.DueMateColors
import com.duemate.presentation.theme.DueMateStatusBar
import com.duemate.shared.resources.Res
import com.duemate.shared.resources.app_name
import com.duemate.shared.resources.landing_feature_bills
import com.duemate.shared.resources.landing_feature_documents
import com.duemate.shared.resources.landing_feature_subscriptions
import com.duemate.shared.resources.landing_get_started
import com.duemate.shared.resources.landing_have_account
import com.duemate.shared.resources.landing_headline
import com.duemate.shared.resources.landing_log_in
import com.duemate.shared.resources.landing_sign_in
import com.duemate.shared.resources.landing_subtitle
import org.jetbrains.compose.resources.stringResource

@Composable
fun LandingScreen(
    onSignIn: () -> Unit,
    onGetStarted: () -> Unit,
) {
    DueMateStatusBar(useLightIcons = false)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DueMateColors.background)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .padding(horizontal = 24.dp)
            .padding(top = 8.dp, bottom = 12.dp),
    ) {
        LandingHeader(onSignIn = onSignIn)
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            PhoneIllustration()
            Spacer(Modifier.height(28.dp))
            Text(
                text = stringResource(Res.string.landing_headline),
                color = DueMateColors.textPrimary,
                fontSize = 28.sp,
                lineHeight = 34.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = (-0.6).sp,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text = stringResource(Res.string.landing_subtitle),
                color = DueMateColors.textSecondary,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(20.dp))
            FeatureRow()
        }
        Button(
            onClick = onGetStarted,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = DueMateColors.primary,
                contentColor = DueMateColors.onPrimary,
            ),
        ) {
            Text(
                text = stringResource(Res.string.landing_get_started),
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
            )
        }
        Spacer(Modifier.height(14.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(Res.string.landing_have_account),
                color = DueMateColors.textMuted,
                fontSize = 13.sp,
            )
            Spacer(Modifier.width(4.dp))
            Text(
                text = stringResource(Res.string.landing_log_in),
                color = DueMateColors.primary,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.clickable(onClick = onSignIn),
            )
        }
    }
}

@Composable
private fun LandingHeader(onSignIn: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        DueMateMark(
            containerColor = DueMateColors.primary,
            iconColor = DueMateColors.onPrimary,
            size = 32.dp,
            cornerRadius = 9.dp,
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = stringResource(Res.string.app_name),
            color = DueMateColors.textPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f),
        )
        Text(
            text = stringResource(Res.string.landing_sign_in),
            color = DueMateColors.primary,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.clickable(onClick = onSignIn),
        )
    }
}

@Composable
private fun FeatureRow() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        FeatureChip(
            label = stringResource(Res.string.landing_feature_subscriptions),
            icon = { RepeatIcon() },
            modifier = Modifier.weight(1f),
        )
        FeatureChip(
            label = stringResource(Res.string.landing_feature_bills),
            icon = { DocumentIcon(DueMateColors.primary, Modifier.size(14.dp)) },
            modifier = Modifier.weight(1f),
        )
        FeatureChip(
            label = stringResource(Res.string.landing_feature_documents),
            icon = { ShieldIcon() },
            modifier = Modifier.weight(1f),
        )
    }
}

@Composable
private fun FeatureChip(
    label: String,
    icon: @Composable () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(DueMateColors.chip)
            .padding(horizontal = 8.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        icon()
        Spacer(Modifier.width(4.dp))
        Text(
            text = label,
            color = DueMateColors.textPrimary,
            fontSize = 10.sp,
            fontWeight = FontWeight.Medium,
            maxLines = 1,
        )
    }
}

@Composable
private fun PhoneIllustration() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(230.dp),
        contentAlignment = Alignment.Center,
    ) {
        PhoneFrame(Modifier.size(width = 132.dp, height = 196.dp))
        OrbitBadge(Modifier.align(Alignment.Center).offset(x = (-78).dp, y = 8.dp)) { RepeatIcon(20.dp) }
        OrbitBadge(
            modifier = Modifier.align(Alignment.Center).offset(x = 74.dp, y = (-62).dp),
            filled = true,
        ) { ShieldIcon(color = DueMateColors.onPrimary, size = 20.dp) }
        OrbitBadge(Modifier.align(Alignment.Center).offset(x = (-70).dp, y = 72.dp)) {
            DocumentIcon(DueMateColors.primary, Modifier.size(18.dp))
        }
        OrbitBadge(Modifier.align(Alignment.Center).offset(x = 76.dp, y = 64.dp)) { CardIcon() }
    }
}

@Composable
private fun PhoneFrame(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .shadow(18.dp, RoundedCornerShape(28.dp), clip = false)
            .clip(RoundedCornerShape(28.dp))
            .background(DueMateColors.surface)
            .border(3.dp, DueMateColors.outline, RoundedCornerShape(28.dp))
            .padding(10.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .width(36.dp)
                    .height(5.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(DueMateColors.chip),
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(46.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(DueMateColors.badge),
            )
            repeat(3) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(22.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(DueMateColors.chip),
                )
            }
        }
    }
}

@Composable
private fun OrbitBadge(
    modifier: Modifier = Modifier,
    filled: Boolean = false,
    icon: @Composable () -> Unit,
) {
    Box(
        modifier = modifier
            .size(46.dp)
            .shadow(10.dp, CircleShape, clip = false)
            .clip(CircleShape)
            .background(if (filled) DueMateColors.primary else DueMateColors.surface)
            .border(
                width = 1.dp,
                color = if (filled) DueMateColors.primary else DueMateColors.chipBorder,
                shape = CircleShape,
            ),
        contentAlignment = Alignment.Center,
    ) {
        icon()
    }
}

@Composable
private fun RepeatIcon(size: androidx.compose.ui.unit.Dp = 14.dp) {
    Canvas(Modifier.size(size)) {
        val stroke = Stroke(width = this.size.minDimension * 0.1f, cap = StrokeCap.Round)
        val color = DueMateColors.primary
        drawArc(
            color = color,
            startAngle = 40f,
            sweepAngle = 250f,
            useCenter = false,
            topLeft = Offset(this.size.width * 0.12f, this.size.height * 0.12f),
            size = Size(this.size.width * 0.76f, this.size.height * 0.76f),
            style = stroke,
        )
        val tip = Offset(this.size.width * 0.78f, this.size.height * 0.28f)
        val arrow = Path().apply {
            moveTo(tip.x - this@Canvas.size.width * 0.16f, tip.y - this@Canvas.size.height * 0.02f)
            lineTo(tip.x, tip.y)
            lineTo(tip.x - this@Canvas.size.width * 0.02f, tip.y + this@Canvas.size.height * 0.16f)
        }
        drawPath(arrow, color, style = stroke)
    }
}

@Composable
private fun ShieldIcon(
    color: androidx.compose.ui.graphics.Color = DueMateColors.primary,
    size: androidx.compose.ui.unit.Dp = 14.dp,
) {
    Canvas(Modifier.size(size)) {
        val stroke = Stroke(width = this.size.minDimension * 0.09f, cap = StrokeCap.Round)
        val path = Path().apply {
            moveTo(this@Canvas.size.width * 0.5f, this@Canvas.size.height * 0.1f)
            lineTo(this@Canvas.size.width * 0.84f, this@Canvas.size.height * 0.24f)
            lineTo(this@Canvas.size.width * 0.84f, this@Canvas.size.height * 0.5f)
            quadraticTo(
                this@Canvas.size.width * 0.84f,
                this@Canvas.size.height * 0.78f,
                this@Canvas.size.width * 0.5f,
                this@Canvas.size.height * 0.92f,
            )
            quadraticTo(
                this@Canvas.size.width * 0.16f,
                this@Canvas.size.height * 0.78f,
                this@Canvas.size.width * 0.16f,
                this@Canvas.size.height * 0.5f,
            )
            lineTo(this@Canvas.size.width * 0.16f, this@Canvas.size.height * 0.24f)
            close()
        }
        drawPath(path, color, style = stroke)
        drawLine(
            color,
            Offset(this.size.width * 0.34f, this.size.height * 0.52f),
            Offset(this.size.width * 0.46f, this.size.height * 0.64f),
            stroke.width,
            StrokeCap.Round,
        )
        drawLine(
            color,
            Offset(this.size.width * 0.46f, this.size.height * 0.64f),
            Offset(this.size.width * 0.68f, this.size.height * 0.4f),
            stroke.width,
            StrokeCap.Round,
        )
    }
}

@Composable
private fun CardIcon() {
    Canvas(Modifier.size(18.dp)) {
        val color = DueMateColors.primary
        val stroke = Stroke(width = size.minDimension * 0.08f, cap = StrokeCap.Round)
        drawRoundRect(
            color = color,
            topLeft = Offset(size.width * 0.08f, size.height * 0.22f),
            size = Size(size.width * 0.84f, size.height * 0.56f),
            cornerRadius = CornerRadius(size.minDimension * 0.1f),
            style = stroke,
        )
        drawLine(
            color,
            Offset(size.width * 0.08f, size.height * 0.4f),
            Offset(size.width * 0.92f, size.height * 0.4f),
            stroke.width,
        )
    }
}
