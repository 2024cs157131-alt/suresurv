package com.earn.surveys.MobiEarn.presentation.screens.main.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.earn.surveys.MobiEarn.domain.models.SurveyPlan
import com.earn.surveys.MobiEarn.presentation.composables.components.DividerComponent

@Composable
fun PlanPaymentDetails(
    plan: SurveyPlan
){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(20.dp)
            )
            .padding(5.dp)
    ) {
        Row(
            modifier = Modifier
                .background(
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    shape = RoundedCornerShape(20.dp)
                )
                .padding(start = 15.dp, end = 15.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            Text(text = "Package Details", color = MaterialTheme.colorScheme.surface,
                style = MaterialTheme.typography.titleMedium)
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Plan", style = MaterialTheme.typography.titleSmall)
            Text(text = plan.planName, style = MaterialTheme.typography.titleMedium)
        }
        DividerComponent(thickness = 1.5.dp, color = MaterialTheme.colorScheme.surfaceVariant)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Surveys", style = MaterialTheme.typography.titleSmall)
            Text(text = "${plan.dailySurvey} Surveys per day", style = MaterialTheme.typography.titleMedium)
        }
        DividerComponent(thickness = 1.5.dp, color = MaterialTheme.colorScheme.surfaceVariant)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Withdraw Limit",style = MaterialTheme.typography.titleSmall)
            Text(text = "ksh${plan.minimumWithdrawal}", style = MaterialTheme.typography.titleMedium)
        }
        DividerComponent(thickness = 1.5.dp, color = MaterialTheme.colorScheme.surfaceVariant)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Monthly Income",style = MaterialTheme.typography.titleSmall)
            Text(text = "ksh${plan.monthlyIncome}", style = MaterialTheme.typography.titleMedium)
        }
        DividerComponent(thickness = 1.5.dp, color = MaterialTheme.colorScheme.surfaceVariant)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Due Today", style = MaterialTheme.typography.titleSmall)
            Text(text = "Ksh ${plan.price}", style = MaterialTheme.typography.titleMedium)
        }
    }
}