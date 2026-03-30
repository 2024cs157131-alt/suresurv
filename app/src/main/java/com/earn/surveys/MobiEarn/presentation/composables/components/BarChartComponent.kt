package com.earn.surveys.MobiEarn.presentation.composables.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import co.yml.charts.axis.AxisData
import co.yml.charts.common.model.Point
import co.yml.charts.ui.barchart.BarChart
import co.yml.charts.ui.barchart.models.BarChartData
import co.yml.charts.ui.barchart.models.BarData
import com.earn.surveys.MobiEarn.domain.models.user.SurveyTaken
import com.earn.surveys.MobiEarn.presentation.viewModels.DataStoreViewModel
import com.earn.surveys.MobiEarn.presentation.viewModels.RoomDatabaseViewModel
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

@Composable
fun BarChartComponent(
    roomDatabaseViewModel: RoomDatabaseViewModel = hiltViewModel(),
    dataStoreViewModel: DataStoreViewModel = hiltViewModel()
) {
    val coloForBar = MaterialTheme.colorScheme.primary
    val email by dataStoreViewModel.getUserEmail().collectAsState(initial = "")
    val user by roomDatabaseViewModel.getUser(email).collectAsState(initial = null)

    val surveysDataTaken = rememberSaveable {
        mutableListOf<BarData>()
    }

    val userSurveys = remember {
        mutableListOf<SurveyTaken>()
    }

    val showBarChart = rememberSaveable {
        mutableStateOf(
            false
        )
    }

    val weekdays = rememberSaveable{
        mutableListOf<String>()
    }

    LaunchedEffect(Unit) {
        delay(1.seconds)
        user?.let { users ->
            surveysDataTaken.clear()
            userSurveys.clear()
            var index = 0
            for (surveyItem in users[0].surveys.reversed()) {
                index ++
                if (index  <= 7 ){
                    val day = when(surveyItem.dayOfWeek){
                        "Mon" -> 1
                        "Tue" -> 2
                        "Wed" -> 3
                        "Thu" -> 4
                        "Fri" -> 5
                        "Sat" -> 6
                        else -> 7
                    }
                    weekdays.add(surveyItem.dayOfWeek)
                    surveysDataTaken.add(
                        BarData(
                            Point(
                                day.toFloat(),
                                surveyItem.surveyAmount.toFloat()
                            ),
                            color = coloForBar
                        )
                    )
                }

            }
        }
        showBarChart.value = true
    }




    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(10.dp)
            ),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.Start
    ) {
        if (showBarChart.value) {


            val xAxisData = AxisData.Builder()
                .axisStepSize(10.dp)
                .steps(weekdays.size - 1)
                .bottomPadding(10.dp)
                .axisLabelAngle(0f)
                .labelData { index -> weekdays[index] }
                .labelAndAxisLinePadding(10.dp)
                .startDrawPadding(20.dp)
                .shouldDrawAxisLineTillEnd(true)
                .build()

            val yAxisData = AxisData.Builder()
                .steps(10)
                .axisOffset(20.dp)
                .labelData { index -> (index * (100 / 10)).toString() }
                .startDrawPadding(20.dp)
                .build()
            val barChartData = BarChartData(
                chartData = surveysDataTaken.toList(),
                xAxisData = xAxisData,
                yAxisData = yAxisData
            )

            Text(text = "Earnings Overview",
                modifier = Modifier.padding(10.dp),
                style = MaterialTheme.typography.titleMedium)
            BarChart(
                modifier = Modifier
                    .height(250.dp)
                    .clip(shape = RoundedCornerShape(10.dp)),
                barChartData = barChartData
            )
        } else {
            ProgressIndicatorCard()
        }
    }
}