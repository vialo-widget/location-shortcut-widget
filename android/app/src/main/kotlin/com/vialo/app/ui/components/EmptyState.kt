package com.vialo.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.vialo.app.ui.theme.VialoDimens

/**
 * "Nothing here yet" surface used by every list-style screen.
 *
 * Visual recipe:
 *   - **Layered hero**: primary tinted circle carrying the icon, plus a
 *     softer secondary circle offset behind it. The offset gives the
 *     hero a small sense of depth so the empty screen doesn't read as
 *     a flat placeholder.
 *   - Warm, generous typography — `headlineMedium` title so the
 *     invitation reads clearly, `bodyLarge` body with breathing room.
 *   - Optional CTA slot below for one-tap actions.
 *
 * Pass [modifier] with `weight(1f)` (or similar) so the surface centres
 * inside whatever container hosts it.
 */
@Composable
fun EmptyState(
    icon: ImageVector,
    title: String,
    body: String,
    modifier: Modifier = Modifier,
    action: (@Composable () -> Unit)? = null,
) {
    Column(
        modifier = modifier.padding(horizontal = VialoDimens.screenH),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        HeroBadge(icon = icon)
        Spacer(Modifier.size(VialoDimens.gapLg))
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.size(VialoDimens.gapMd))
        Text(
            text = body,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
        if (action != null) {
            Spacer(Modifier.size(VialoDimens.gapLg))
            action()
        }
    }
}

/**
 * Layered circular hero — a soft outer halo behind a tinted circle
 * carrying the icon. The halo is offset behind the primary one so the
 * composition reads as intentional depth rather than a single flat token.
 */
@Composable
private fun HeroBadge(icon: ImageVector) {
    Box(
        modifier = Modifier.size(HALO_SIZE),
        contentAlignment = Alignment.Center,
    ) {
        // Halo — behind, offset, softer secondary tint. Same size as the
        // Box so the offset shifts it into the corner rather than
        // resizing the composition.
        Box(
            modifier = Modifier
                .size(VialoDimens.avatarLg)
                .offset(x = 20.dp, y = 20.dp)
                .background(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = CircleShape,
                ),
        )
        // Primary badge — front and centre, carries the icon.
        Box(
            modifier = Modifier
                .size(VialoDimens.avatarLg)
                .background(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = CircleShape,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.size(VialoDimens.iconXl),
            )
        }
    }
}

private val HALO_SIZE = 128.dp
