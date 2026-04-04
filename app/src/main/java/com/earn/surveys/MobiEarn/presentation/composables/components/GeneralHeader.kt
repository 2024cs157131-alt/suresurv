package com.earn.surveys.MobiEarn.presentation.composables.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController

@Composable
fun GeneralHeader(
    navController: NavController,
    title: String,
    onBackPressed: (() -> Unit)? = null
){
    Row(
        modifier = Modifier.fillMaxWidth()
            .background(color = MaterialTheme.colorScheme.surface),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(modifier = Modifier.weight(3F)) {
            if (title != "How To Earn Online"){
                BackArrowComponent(navController, onBackPressed)
            }
        }
        Row(modifier = Modifier.weight(7F)) {
            Text(text = title, style = MaterialTheme.typography.titleMedium )
        }
    }
}
