package com.earn.surveys.MobiEarn.presentation.composables.components.survey

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.presentation.viewModels.DataStoreViewModel
import com.earn.surveys.MobiEarn.presentation.viewModels.RoomDatabaseViewModel
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

@Composable
fun SurveysTopCard(
    roomDatabaseViewModel: RoomDatabaseViewModel = hiltViewModel(),
    dataStoreViewModel: DataStoreViewModel = hiltViewModel()
) {
    val email by dataStoreViewModel.getUserEmail().collectAsState(initial = "")
    val usersList by roomDatabaseViewModel.getUser(email).collectAsState(initial = emptyList())
    val accountBalance = rememberSaveable {
        mutableIntStateOf(0)
    }
    LaunchedEffect(Unit) {
        delay(1.seconds)
        accountBalance.intValue = 0
        if (usersList.isNotEmpty()){
            usersList.let { users ->
                val surveys = users[0].surveys
                for(item in surveys){
                    accountBalance.intValue = item.surveyAmount + accountBalance.value
                }
            }
        }

    }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(170.5.dp)
            .background(
                color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(20.dp)
            ),
    ) {
        Image(
            painter = painterResource(id = R.drawable.green_background),
            contentDescription = "Background image",
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.clip(shape = RoundedCornerShape(20.dp)).fillMaxSize()
        )
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Column(modifier = Modifier.weight(1F)) {
                Text(
                    text = "Total Balance",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.surface
                )
                Text(
                    text = "Ksh " + accountBalance.intValue,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.surface
                )
            }
            Row(modifier = Modifier.weight(1F)) {
                Column(Modifier.weight(4.97F)) {
                    Text(text = "Your Balance", color = MaterialTheme.colorScheme.surface)
                    Text(
                        text = "Ksh "+ accountBalance.intValue,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.surface
                    )
                }
                Divider(
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(1.dp)
                        .weight(0.06F)
                )
                Column(
                    Modifier
                        .weight(4.97F)
                        .padding(start = 20.dp)
                ) {
                    Text(text = "Loyalty Points", color = MaterialTheme.colorScheme.surface)
                    Text(
                        text = "0",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.surface
                    )
                }

            }

        }
    }

}