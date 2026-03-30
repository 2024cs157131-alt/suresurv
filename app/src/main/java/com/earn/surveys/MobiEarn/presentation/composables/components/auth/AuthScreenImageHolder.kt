package com.earn.surveys.MobiEarn.presentation.composables.components.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun AuthScreenImageHolder(
    image: Int,
    imagePadding : Dp
){
    Image(painter = painterResource(id = image), contentDescription = "Image",
    modifier = Modifier.padding(imagePadding).height(80.dp).width(80.dp))
}