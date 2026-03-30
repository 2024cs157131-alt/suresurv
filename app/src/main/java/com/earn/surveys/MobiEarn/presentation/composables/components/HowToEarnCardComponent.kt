package com.earn.surveys.MobiEarn.presentation.composables.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.earn.surveys.MobiEarn.domain.models.MoneyMaking

@Composable
fun HowToEarnCardComponent(
    moneyMaking: MoneyMaking
) {
    Box(
        modifier = Modifier.padding(top = 10.dp)
    ) {
        Column(modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .background(
                color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(20.dp)
            )
            .padding(20.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.5F),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = moneyMaking.method, style = MaterialTheme.typography.titleLarge)
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1.5F),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(moneyMaking.description)
            }
        }
    }
}