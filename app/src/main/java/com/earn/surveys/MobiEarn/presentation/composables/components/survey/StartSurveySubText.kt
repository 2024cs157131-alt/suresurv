package com.earn.surveys.MobiEarn.presentation.composables.components.survey

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun StartSurveySubText(
    icon: Int,
    text: String
) {
    Row(modifier = Modifier.fillMaxWidth().padding(10.dp),
    horizontalArrangement = Arrangement.SpaceAround) {
        Image(painter = painterResource(id = icon), contentDescription = "confetti",
        modifier = Modifier.width(30.dp).height(30.dp).weight(3F))
        Text(text = text, modifier = Modifier.weight(7F),
            style = MaterialTheme.typography.titleSmall)
    }

}