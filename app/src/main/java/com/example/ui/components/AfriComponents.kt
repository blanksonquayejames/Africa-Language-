package com.example.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.model.ToneLevel
import com.example.ui.theme.ToneHighColor
import com.example.ui.theme.ToneLowColor
import com.example.ui.theme.ToneMidColor

/**
 * Geometric Kente-inspired horizontal accent divider drawn cleanly via Canvas.
 */
@Composable
fun KenteAccentStrip(modifier: Modifier = Modifier) {
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val tertiary = MaterialTheme.colorScheme.tertiary

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(5.dp)
    ) {
        val segmentCount = 12
        val segWidth = size.width / segmentCount
        val palette = listOf(primary, secondary, tertiary, secondary)
        for (i in 0 until segmentCount) {
            drawRect(
                color = palette[i % palette.size],
                topLeft = Offset(i * segWidth, 0f),
                size = androidx.compose.ui.geometry.Size(segWidth + 1f, size.height)
            )
        }
    }
}

/**
 * Visualizes tonal contours (High / Mid / Low) as stepped musical pitch bars.
 */
@Composable
fun ToneContourPill(
    tones: List<ToneLevel>,
    modifier: Modifier = Modifier
) {
    if (tones.isEmpty()) return
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHigh
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            tones.forEach { tone ->
                val (heightDp, color, label) = when (tone) {
                    ToneLevel.HIGH -> Triple(18.dp, ToneHighColor, "H")
                    ToneLevel.MID -> Triple(12.dp, ToneMidColor, "M")
                    ToneLevel.LOW -> Triple(7.dp, ToneLowColor, "L")
                }
                Box(
                    modifier = Modifier
                        .width(10.dp)
                        .height(heightDp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(color)
                )
            }
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = tones.joinToString("·") {
                    when (it) {
                        ToneLevel.HIGH -> "H"
                        ToneLevel.MID -> "M"
                        ToneLevel.LOW -> "L"
                    }
                },
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun AudioPlayButton(
    isPlaying: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.primaryContainer,
    contentColor: Color = MaterialTheme.colorScheme.onPrimaryContainer
) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val alpha by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 0.55f,
        animationSpec = infiniteRepeatable(
            animation = tween(550),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseAlpha"
    )

    FilledTonalIconButton(
        onClick = onClick,
        modifier = modifier.size(48.dp),
        shape = CircleShape,
        colors = IconButtonDefaults.filledTonalIconButtonColors(
            containerColor = containerColor,
            contentColor = contentColor.copy(alpha = if (isPlaying) alpha else 1f)
        )
    ) {
        Icon(
            imageVector = if (isPlaying) Icons.Filled.GraphicEq else Icons.AutoMirrored.Filled.VolumeUp,
            contentDescription = stringResource(R.string.cd_play_audio)
        )
    }
}

fun formatBytesReadable(bytes: Long): String {
    if (bytes <= 0L) return "0 KB"
    val kb = bytes / 1024.0
    return if (kb < 1024.0) {
        "${kb.toInt().coerceAtLeast(1)} KB"
    } else {
        String.format("%.1f MB", kb / 1024.0)
    }
}
