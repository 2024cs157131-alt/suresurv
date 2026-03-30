package com.earn.surveys.MobiEarn.presentation.screens.welcomeSlides

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PagerIndicator(
    page: Int
) {
    val itemsSize = listOf(
        0, 1, 2
    )
    Row() {
        repeat(times = itemsSize.size) {
            Box(
                modifier = Modifier
                    .padding(10.dp)
                    .background(
                        color = when (page) {
                            it -> MaterialTheme.colorScheme.onSurface
                            else -> MaterialTheme.colorScheme.primary
                        }, shape = RoundedCornerShape(5.dp)
                    )
                    .width(10.dp)
                    .height(10.dp)
            )
        }
    }

}