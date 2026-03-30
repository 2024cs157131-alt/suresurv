package com.earn.surveys.MobiEarn.presentation.composables.components.survey

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.earn.surveys.MobiEarn.domain.models.Survey
import com.earn.surveys.MobiEarn.domain.models.user.SurveyTaken
import com.earn.surveys.MobiEarn.presentation.composables.components.ProgressIndicatorCard
import com.earn.surveys.MobiEarn.presentation.screens.navigation.NavigationRoutes
import com.earn.surveys.MobiEarn.presentation.viewModels.DataStoreViewModel
import com.earn.surveys.MobiEarn.presentation.viewModels.RoomDatabaseViewModel
import com.earn.surveys.MobiEarn.utils.ReturnTodayDate
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

@Composable
fun SurveyQuestionCardComponent(
    survey: Survey,
    resetTimer: () -> Unit,
    timeLeft: Int,
    navController: NavController,
    dataStoreViewModel: DataStoreViewModel = hiltViewModel(),
    roomDatabaseViewModel: RoomDatabaseViewModel = hiltViewModel(),
) {
    val email by dataStoreViewModel.getUserEmail().collectAsState(initial = "")
    val users by roomDatabaseViewModel.getUser(email).collectAsState(initial = emptyList())
    val surveyTaken by dataStoreViewModel.getSurveyTaken().collectAsState(initial = false)
    val questionsSize = survey.surveyQuestions.size
    val surveyQuestionNumber = remember {
        mutableIntStateOf(
            0
        )
    }
    val submit = remember {
        mutableStateOf(false)
    }

    var inputTextFieldAnswer by remember {
        mutableStateOf("")
    }
    if (submit.value) {
        LaunchedEffect(Unit) {
            delay(2.seconds)
            users[0].let { user ->
                val dayOfWeek: String = ReturnTodayDate().todayWeekDay()
                val survey1 = SurveyTaken(
                    survey.surveyAmount, dayOfWeek,ReturnTodayDate().todayDate(), survey.surveyId
                )
                val userSurvey = mutableListOf<SurveyTaken>()
                userSurvey.clear()
                if (surveyTaken) {
                    for (surveyItem in user.surveys) {
                        userSurvey.add(surveyItem)
                    }
                    userSurvey.add(survey1)
                } else {
                    user.surveys = emptyList()
                    userSurvey.add(survey1)
                }

                user.surveys = userSurvey
                if (survey.surveyId != "1") {
                    user.lastSurveyTakenDate = ReturnTodayDate().todayDate()
                    user.numberOfSurveysTaken++
                }
                roomDatabaseViewModel.upsertUser(user)
                dataStoreViewModel.saveSurveyTaken(true)
                dataStoreViewModel.saveSurveyAmount(survey.surveyAmount.toString())
                navController.navigate(NavigationRoutes.SurveyFinal.navigationRoute)
            }
        }
    }
    Box(
        contentAlignment = Alignment.Center
    ) {
        Column(
            Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .weight(2F)
                    .fillMaxWidth()
                    .background(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(topEnd = 20.dp, topStart = 20.dp)
                    )
                    .padding(10.dp)
            ) {
                Text(
                    text = survey.surveyQuestions[surveyQuestionNumber.intValue].surveyQuestion,
                    style = MaterialTheme.typography.titleMedium
                )
            }
            LazyColumn(
                modifier = Modifier
                    .weight(6.5F)
                    .fillMaxWidth()
                    .border(width = 4.dp, color = MaterialTheme.colorScheme.surface)
                    .background(
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ),
//                    .padding(10.dp),
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item {
                    when (survey.surveyQuestions[surveyQuestionNumber.intValue].surveyType) {
                        1 -> {

                            SimpleRadioButtonComponent(survey.surveyQuestions[surveyQuestionNumber.intValue].surveyAnswers)
                        }

                        2 -> {
                            InputTextField(inputTextFieldAnswer, onChangeAnswer = {
                                inputTextFieldAnswer = it
                            })
                        }

                        3 -> {
                            survey.surveyQuestions[surveyQuestionNumber.intValue].surveyAnswers.forEach {
                                SimpleCheckboxComponent(it)
                            }

                        }
                    }
                }
            }
            Column(
                modifier = Modifier
                    .weight(1.5F)
                    .background(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(bottomEnd = 20.dp, bottomStart = 20.dp)
                    )
                    .padding(13.dp)
            ) {
                Button(onClick = {
                    if (surveyQuestionNumber.intValue < questionsSize - 1) {
                        surveyQuestionNumber.intValue++
                        resetTimer()
                    } else {
                        submit.value = true
                    }
                }, enabled = when (timeLeft) {
                    0 -> true
                    else -> false
                }, modifier = Modifier.fillMaxWidth(), content = {
                    Text(
                        text = if (submit.value) "Submit" else "Next",
                        modifier = Modifier.padding(3.dp),
                        color = MaterialTheme.colorScheme.surface
                    )
                })
            }
        }
        if (submit.value) {
            ProgressIndicatorCard()
        }
    }
}
