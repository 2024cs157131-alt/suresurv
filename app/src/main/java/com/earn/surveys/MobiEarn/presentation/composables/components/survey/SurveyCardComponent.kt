package com.earn.surveys.MobiEarn.presentation.composables.components.survey

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.domain.models.Survey
import com.earn.surveys.MobiEarn.presentation.screens.navigation.NavigationRoutes
import com.earn.surveys.MobiEarn.presentation.viewModels.DataStoreViewModel
import com.earn.surveys.MobiEarn.presentation.viewModels.RoomDatabaseViewModel
import com.earn.surveys.MobiEarn.utils.ReturnTodayDate

@Composable
fun SurveyCardComponent(
    navController: NavController,
    survey: Survey,
    dataStoreViewModel: DataStoreViewModel = hiltViewModel(),
    roomDatabaseViewModel: RoomDatabaseViewModel = hiltViewModel()
) {
    val email by dataStoreViewModel.getUserEmail().collectAsState(initial = "")
    val user by roomDatabaseViewModel.getUser(email).collectAsState(initial = emptyList())
    val getDate = ReturnTodayDate()

    Box(
        modifier = Modifier.padding(top = 10.dp)
    ) {
        Column(modifier = Modifier
            .fillMaxWidth()
            .height(110.dp)
            .background(
                color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(20.dp)
            )
            .clickable {
                if (user.isNotEmpty()) {
                    user[0].let {
                        if (getDate.todayDate() != it.lastSurveyTakenDate) {
                            it.numberOfSurveysTaken = 0
                            roomDatabaseViewModel.upsertUser(it)
                            when (it.accountPlan) {
                                0 -> {
                                    if (survey.surveyPaid) {
                                        dataStoreViewModel.savePremiumAlertDialog(true)
                                    } else {
                                        if (it.numberOfSurveysTaken < 1 || survey.surveyId == "1") {
                                            dataStoreViewModel.saveSurveyId(survey.surveyId)
                                            navController.navigate(NavigationRoutes.StartSurvey.navigationRoute)
                                        } else {
                                            dataStoreViewModel.saveSurveyAlertDialog(true)
                                        }
                                    }
                                }

                                1 -> {
                                    if (it.numberOfSurveysTaken < 5 || survey.surveyId == "1") {
                                        dataStoreViewModel.saveSurveyId(survey.surveyId)
                                        navController.navigate(NavigationRoutes.StartSurvey.navigationRoute)
                                    } else {
                                        dataStoreViewModel.saveSurveyAlertDialog(true)
                                    }
                                }

                                2 -> {
                                    if (it.numberOfSurveysTaken < 10 || survey.surveyId == "1") {
                                        dataStoreViewModel.saveSurveyId(survey.surveyId)
                                        navController.navigate(NavigationRoutes.StartSurvey.navigationRoute)
                                    } else {
                                        dataStoreViewModel.saveSurveyAlertDialog(true)
                                    }
                                }

                                3 -> {
                                    if (it.numberOfSurveysTaken < 20 || survey.surveyId == "1") {
                                        dataStoreViewModel.saveSurveyId(survey.surveyId)
                                        navController.navigate(NavigationRoutes.StartSurvey.navigationRoute)
                                    } else {
                                        dataStoreViewModel.saveSurveyAlertDialog(true)
                                    }
                                }
                            }
                        } else {
                            when (it.accountPlan) {
                                0 -> {
                                    if (survey.surveyPaid) {
                                        dataStoreViewModel.savePremiumAlertDialog(true)
                                    } else {
                                        if (it.numberOfSurveysTaken < 1 || survey.surveyId == "1") {
                                            dataStoreViewModel.saveSurveyId(survey.surveyId)
                                            navController.navigate(NavigationRoutes.StartSurvey.navigationRoute)
                                        } else {
                                            dataStoreViewModel.saveSurveyAlertDialog(true)
                                        }
                                    }
                                }

                                1 -> {
                                    if (it.numberOfSurveysTaken < 5 || survey.surveyId == "1") {
                                        dataStoreViewModel.saveSurveyId(survey.surveyId)
                                        navController.navigate(NavigationRoutes.StartSurvey.navigationRoute)
                                    } else {
                                        dataStoreViewModel.saveSurveyAlertDialog(true)
                                    }
                                }

                                2 -> {
                                    if (it.numberOfSurveysTaken < 10 || survey.surveyId == "1") {
                                        dataStoreViewModel.saveSurveyId(survey.surveyId)
                                        navController.navigate(NavigationRoutes.StartSurvey.navigationRoute)
                                    } else {
                                        dataStoreViewModel.saveSurveyAlertDialog(true)
                                    }
                                }

                                3 -> {
                                    if (it.numberOfSurveysTaken < 20 || survey.surveyId == "1") {
                                        dataStoreViewModel.saveSurveyId(survey.surveyId)
                                        navController.navigate(NavigationRoutes.StartSurvey.navigationRoute)
                                    } else {
                                        dataStoreViewModel.saveSurveyAlertDialog(true)
                                    }
                                }
                            }
                        }

                    }
                }
            }
            .padding(20.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1F),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = survey.surveyCategory, style = MaterialTheme.typography.titleMedium)
                Row(
                    modifier = Modifier,
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    if (survey.surveyPaid) {
                        Image(
                            painter = painterResource(id = R.drawable.crown),
                            contentDescription = "Logo",
                            modifier = Modifier
                                .padding(end = 5.dp)
                                .height(25.dp)
                                .width(25.dp)
                        )
                    }
                    Row(
                        modifier = Modifier
                            .background(
                                color = MaterialTheme.colorScheme.inverseOnSurface,
                                shape = RoundedCornerShape(20.dp)
                            )
                            .padding(start = 10.dp, end = 10.dp, bottom = 3.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Ksh " + survey.surveyAmount.toString(),
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.surface,
                        )
                    }
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1F),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = survey.surveyQuestions.size.toString() + " questions")
            }
        }
    }
}