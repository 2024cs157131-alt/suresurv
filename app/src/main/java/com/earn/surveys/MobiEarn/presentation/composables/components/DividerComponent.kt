package com.earn.surveys.MobiEarn.presentation.composables.components

import androidx.compose.material3.Divider
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp

@Composable
fun DividerComponent(
    thickness : Dp,
    color: Color
){
    Divider(
        thickness = thickness,
        color = color
    )
}