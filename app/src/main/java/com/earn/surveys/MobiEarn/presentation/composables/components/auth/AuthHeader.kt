package com.earn.surveys.MobiEarn.presentation.composables.components.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign

@Composable
fun AuthHeader(
    bigHeader: String,
    smallHeader: String
) {
    Column(modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = bigHeader, style = MaterialTheme.typography.titleLarge)
        Text(text = smallHeader, textAlign = TextAlign.Center)
    }

}