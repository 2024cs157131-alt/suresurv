package com.earn.surveys.MobiEarn.presentation.composables.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.domain.models.user.SurveyTaken

@Composable
fun TransactionItem(
    surveyTaken: SurveyTaken
) {
    Divider(
        thickness = 1.dp, color = Color.Black
    )
    Column(modifier = Modifier
        .fillMaxWidth()
        .padding(10.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = surveyTaken.dayOfWeek, style = MaterialTheme.typography.titleSmall)
            Text(text = surveyTaken.date, style = MaterialTheme.typography.titleSmall)
        }

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .height(40.dp)
                        .border(
                            width = 1.dp,
                            color = Color.Black,
                            shape = RoundedCornerShape(40.dp)
                        )
                        .background(
                            color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(
                                40.dp
                            )
                        ), contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.data_analytics),
                        contentDescription = "",
                        modifier = Modifier
                            .width(20.dp)
                            .height(20.dp)
                    )
                }
                Column(
                    modifier = Modifier.padding(5.dp),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.Start
                ) {
                    Text(text = "Completed Survey", style = MaterialTheme.typography.titleSmall)
                    Text(text = surveyTaken.surveyID)
                }
            }
            Column(
                modifier = Modifier.padding(5.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = "Ksh ${surveyTaken.surveyAmount}",
                    style = MaterialTheme.typography.titleSmall
                )
            }
        }
    }
}

