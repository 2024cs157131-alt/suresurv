package com.earn.surveys.MobiEarn.presentation.screens.main.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.earn.surveys.MobiEarn.domain.models.SurveyPlan
import com.earn.surveys.MobiEarn.presentation.composables.components.DividerComponent

@Composable
fun PlanCard(
    plan: SurveyPlan,
    selectedPlanIndex: Int,
    planIndex: Int,
    onPlanSelected: () -> Unit,
    currentAccountPlan: Int
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onPlanSelected()
            }
            .background(
                color = when (planIndex) {
                    selectedPlanIndex -> MaterialTheme.colorScheme.surfaceVariant
                    else -> MaterialTheme.colorScheme.surface
                },
                shape = RoundedCornerShape(10.dp)
            )
            .border(
                width = 3.dp,
                color = when (planIndex) {
                    selectedPlanIndex -> MaterialTheme.colorScheme.primary
                    else -> MaterialTheme.colorScheme.surface
                },
                shape = RoundedCornerShape(10.dp)
            )
            .padding(10.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = plan.planName, style = MaterialTheme.typography.titleMedium)
            RadioButton(selected = planIndex == selectedPlanIndex, onClick = {
                onPlanSelected()
            })
        }
        DividerComponent(
            thickness = 5.dp, color = when (planIndex) {
                selectedPlanIndex -> MaterialTheme.colorScheme.surfaceVariant
                else -> MaterialTheme.colorScheme.surface
            }
        )
        Row(modifier = Modifier.fillMaxWidth()) {
            Text(text = "${plan.dailySurvey} Surveys per day", style = MaterialTheme.typography.titleSmall)
            if (currentAccountPlan == planIndex){
                Row(
                    modifier = Modifier.padding(start = 5.dp).background(color = MaterialTheme.colorScheme.inverseOnSurface,
                        shape = RoundedCornerShape(10.dp)
                    ),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        modifier = Modifier.padding(start = 5.dp, end = 5.dp),
                        text = "Current",
                        style = MaterialTheme.typography.titleSmall,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.surface
                    )
                }
            }
        }
            DividerComponent(
                thickness = 2.dp, color = when (planIndex) {
                    selectedPlanIndex -> MaterialTheme.colorScheme.surfaceVariant
                    else -> MaterialTheme.colorScheme.surface
                }
            )
            if (plan.dailyIncome != 0) {
                Text(text = "Expected monthly income Ksh${plan.monthlyIncome} / month",
                    style = MaterialTheme.typography.titleSmall)
                DividerComponent(
                    thickness = 2.dp, color = when (planIndex) {
                        selectedPlanIndex -> MaterialTheme.colorScheme.surfaceVariant
                        else -> MaterialTheme.colorScheme.surface
                    }
                )
                Text(text = "Expected daily income Ksh${plan.dailyIncome} / day",
                    style = MaterialTheme.typography.titleSmall)
                DividerComponent(
                    thickness = 2.dp, color = when (planIndex) {
                        selectedPlanIndex -> MaterialTheme.colorScheme.surfaceVariant
                        else -> MaterialTheme.colorScheme.surface
                    }
                )
            }
            Text(text = "Minimum Withdrawal: ksh${plan.minimumWithdrawal}",
                style = MaterialTheme.typography.titleSmall)
            DividerComponent(
                thickness = 2.dp, color = when (planIndex) {
                    selectedPlanIndex -> MaterialTheme.colorScheme.surfaceVariant
                    else -> MaterialTheme.colorScheme.surface
                }
            )
            Text(text = "Expected earnings per survey: Ksh ${plan.earningPerSurvey}",
                style = MaterialTheme.typography.titleSmall)
            DividerComponent(
                thickness = 2.dp, color = when (planIndex) {
                    selectedPlanIndex -> MaterialTheme.colorScheme.surfaceVariant
                    else -> MaterialTheme.colorScheme.surface
                }
            )
            Text(
                text = when (plan.price) {
                    0.toString() -> "Price : Free"
                    else -> "Price : Ksh ${plan.price}"
                }, style = MaterialTheme.typography.titleMedium
            )
        }
}