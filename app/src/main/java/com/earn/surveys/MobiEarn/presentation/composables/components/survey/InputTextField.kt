package com.earn.surveys.MobiEarn.presentation.composables.components.survey

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun InputTextField(
    textFieldValue: String,
    onChangeAnswer: (String) -> Unit
) {
    OutlinedTextField(
        value = textFieldValue,
        onValueChange = onChangeAnswer,
        modifier = Modifier.fillMaxWidth(),
        placeholder = {
            Text(text = "Enter your answer", style = MaterialTheme.typography.bodyMedium)
        },
        supportingText = {
            if (textFieldValue.length < 3) {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = "Valid answer required",
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    )
}