package com.juliassistant.juliE.core.ui.component

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.juliassistant.juliE.core.ui.designsystem.CardCornerRadius
import com.juliassistant.juliE.core.ui.designsystem.JuliESpacing

fun Modifier.shimmerEffect(shape: Shape = RoundedCornerShape(8.dp)): Modifier = composed {
    val transition = rememberInfiniteTransition(label = "ShimmerTransition")
    val translateAnim = transition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "ShimmerTranslate"
    )

    val color1 = MaterialTheme.colorScheme.surfaceVariant
    val color2 = MaterialTheme.colorScheme.outlineVariant
    val color3 = MaterialTheme.colorScheme.surfaceVariant

    val brush = Brush.linearGradient(
        colors = listOf(color1, color2, color3),
        start = Offset.Zero,
        end = Offset(x = translateAnim.value, y = translateAnim.value)
    )

    this.background(brush = brush, shape = shape)
}

@Composable
fun ShimmerEffect(modifier: Modifier = Modifier, shape: Shape = RoundedCornerShape(8.dp)) {
    Box(modifier = modifier.shimmerEffect(shape))
}

@Composable
fun SkeletonText(width: Dp, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .width(width)
            .height(16.dp)
            .shimmerEffect(RoundedCornerShape(8.dp))
    )
}

@Composable
fun SkeletonCircle(size: Dp, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(size)
            .shimmerEffect(CircleShape)
    )
}

@Composable
fun SkeletonCard(modifier: Modifier = Modifier) {
    JuliCard(
        modifier = modifier.fillMaxWidth(),
        variant = CardVariant.Filled
    ) {
        Column(modifier = Modifier.padding(JuliESpacing.xs)) {
            SkeletonText(width = 150.dp)
            Spacer(modifier = Modifier.height(JuliESpacing.sm))
            SkeletonText(width = 250.dp)
        }
    }
}
