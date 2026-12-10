package com.example.componentkit.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier

/**
 * A row of stars from 1 to [maxRating]. Stateless: the caller owns [rating]
 * and tapping a star reports the new value through [onRatingChange].
 */
@Composable
fun KitRatingBar(
    rating: Int,
    onRatingChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    maxRating: Int = 5
) {
    Row(modifier = modifier) {
        for (star in 1..maxRating) {
            val selected = star <= rating
            // Each star fades between the "empty" and "filled" theme colors.
            val tint by animateColorAsState(
                targetValue = if (selected) {
                    MaterialTheme.colorScheme.tertiary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
                label = "starTint"
            )
            IconButton(onClick = { onRatingChange(star) }) {
                Icon(
                    imageVector = if (selected) Icons.Filled.Star else Icons.Outlined.StarOutline,
                    contentDescription = "Rate $star of $maxRating",
                    tint = tint
                )
            }
        }
    }
}
