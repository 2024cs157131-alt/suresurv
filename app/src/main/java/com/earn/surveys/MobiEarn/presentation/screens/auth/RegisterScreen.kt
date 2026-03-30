package com.earn.surveys.MobiEarn.presentation.screens.auth

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.domain.models.user.SurveyTaken
import com.earn.surveys.MobiEarn.domain.models.user.User
import com.earn.surveys.MobiEarn.presentation.composables.components.BackArrowComponent
import com.earn.surveys.MobiEarn.presentation.composables.components.DividerComponent
import com.earn.surveys.MobiEarn.presentation.composables.components.ProgressIndicatorCard
import com.earn.surveys.MobiEarn.presentation.composables.components.auth.AuthHeader
import com.earn.surveys.MobiEarn.presentation.composables.components.auth.AuthHelperMessage
import com.earn.surveys.MobiEarn.presentation.composables.components.auth.AuthScreenImageHolder
import com.earn.surveys.MobiEarn.presentation.screens.navigation.NavigationRoutes
import com.earn.surveys.MobiEarn.presentation.viewModels.DataStoreViewModel
import com.earn.surveys.MobiEarn.presentation.viewModels.RoomDatabaseViewModel
import com.earn.surveys.MobiEarn.utils.RandomNumberGenerator
import com.earn.surveys.MobiEarn.utils.ReturnTodayDate
import kotlinx.coroutines.delay
import java.util.regex.Pattern
import kotlin.time.Duration.Companion.seconds

@Composable
fun RegisterScreen(
    navController: NavController,
    roomDatabaseViewModel: RoomDatabaseViewModel = hiltViewModel(),
    dataStoreViewModel: DataStoreViewModel = hiltViewModel()
) {


    val appName = stringResource(id = R.string.app_name)
    val fullNameValue = remember {
        mutableStateOf(
            ""
        )
    }
    val emailValue = remember {
        mutableStateOf(
            ""
        )
    }
    val phoneNumberValue = remember {
        mutableStateOf(
            ""
        )
    }
    val passwordValue = remember {
        mutableStateOf(
            ""
        )
    }
    val fullNameValueError = remember {
        mutableStateOf(
            false
        )
    }
    val emailValueError = remember {
        mutableStateOf(
            false
        )
    }
    val phoneNumberValueError = remember {
        mutableStateOf(
            false
        )
    }
    val passwordValueError = remember {
        mutableStateOf(
            false
        )
    }
    val savingData = remember{
        mutableStateOf(false)
    }

    val context = LocalContext.current



    fun validateFields() {
        if (fullNameValue.value.length < 3) {
            fullNameValueError.value = true
            return
        } else {
            fullNameValueError.value = false
        }

        val emailPattern =
            "^[_A-Za-z0-9-]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$"
        if (!Pattern.compile(emailPattern).matcher(emailValue.value.replace(" ", "")).matches()) {
            emailValueError.value = true
            return
        } else {
            emailValueError.value = false
        }

        val phonePattern = "^[+]?[0-9]{10,13}\$"
        if (!Pattern.compile(phonePattern).matcher(phoneNumberValue.value).matches()) {
            phoneNumberValueError.value = true
            return
        } else {
            phoneNumberValueError.value = false
        }

        if (passwordValue.value.length < 6) {
            passwordValueError.value = true
            return
        } else {
            passwordValueError.value = false
        }
        savingData.value = true
    }

    if (savingData.value){
        LaunchedEffect(Unit) {
            delay(4.seconds)
            val referralID = RandomNumberGenerator().generateAlphanumericString()

            val survey1 = SurveyTaken(
                0,"Mon", ReturnTodayDate().todayDate(),RandomNumberGenerator().generateAlphanumericString()
            )
            val survey2 = SurveyTaken(
                0,"Tue",ReturnTodayDate().todayDate(), RandomNumberGenerator().generateAlphanumericString()
            )
            val survey3 = SurveyTaken(
                0,"Wed",ReturnTodayDate().todayDate(),RandomNumberGenerator().generateAlphanumericString()
            )
            val survey4 = SurveyTaken(
                0,"Thu",ReturnTodayDate().todayDate(),RandomNumberGenerator().generateAlphanumericString()
            )
            val survey5 = SurveyTaken(
                0,"Fri",ReturnTodayDate().todayDate(),RandomNumberGenerator().generateAlphanumericString()
            )
            val survey6 = SurveyTaken(
                0,"Sat",ReturnTodayDate().todayDate(),RandomNumberGenerator().generateAlphanumericString()
            )
            val survey7 = SurveyTaken(
                0,"Sun",ReturnTodayDate().todayDate(),RandomNumberGenerator().generateAlphanumericString()
            )
            val userSurvey = mutableListOf<SurveyTaken>()
            userSurvey.add(survey1)
            userSurvey.add(survey2)
            userSurvey.add(survey3)
            userSurvey.add(survey4)
            userSurvey.add(survey5)
            userSurvey.add(survey6)
            userSurvey.add(survey7)
            val user = User(
                fullName = fullNameValue.value,
                email = emailValue.value,
                password = passwordValue.value,
                phoneNumber = phoneNumberValue.value.toInt(),
                referralID = referralID,
                accountPlan = 0,
                lastSurveyTakenDate = ReturnTodayDate().todayDate(),
                numberOfSurveysTaken = 0,
                surveys = userSurvey
            )
            roomDatabaseViewModel.upsertUser(user)
            dataStoreViewModel.saveUserEmail(emailValue.value)
            dataStoreViewModel.saveUserIsRegistered(true)
            dataStoreViewModel.saveUserLoggedOut(false)
            dataStoreViewModel.saveShowLoggedOutDialog(false)
            savingData.value = false
            Toast.makeText(context, "Account created successfully", Toast.LENGTH_LONG).show()
            navController.navigate(NavigationRoutes.Referral.navigationRoute)
        }
    }


    Box(
        contentAlignment = Alignment.Center
    ) {

        Column(
            modifier = Modifier
                .background(color = MaterialTheme.colorScheme.primary)
                .fillMaxSize()
                .padding(13.dp)
        ) {
            BackArrowComponent(navController)
            Column(
                modifier = Modifier
                    .fillMaxSize(),
                verticalArrangement = Arrangement.Center,
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    AuthScreenImageHolder(image = R.drawable.icon, imagePadding = 10.dp)
                }
                DividerComponent(thickness = 6.dp, color = MaterialTheme.colorScheme.primary)
                Column(
                    modifier = Modifier
                        .background(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(
                                20.dp
                            )
                        )
                        .fillMaxWidth()
                        .padding(13.dp),
                    verticalArrangement = Arrangement.Center,
                ) {
                    AuthHeader(bigHeader = "Welcome", smallHeader = "Register into your $appName account to take surveys and earn money")
                    OutlinedTextField(
                        value = fullNameValue.value,
                        onValueChange = {
                            fullNameValue.value = it
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text(text = "Full Name")
                        },
                        placeholder = {
                            Text(
                                text = "Enter Full Name",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        },
                        leadingIcon = {
                            Image(
                                painter = painterResource(id = R.drawable.user),
                                contentDescription = "Text Field Icon",
                                modifier = Modifier.width(25.dp)
                            )
                        },
                        supportingText = {
                            if (fullNameValueError.value) {
                                Text(
                                    modifier = Modifier.fillMaxWidth(),
                                    text = "Valid name required",
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        },
                    )
                    OutlinedTextField(
                        value = emailValue.value,
                        onValueChange = {
                            emailValue.value = it
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text(text = "Email")
                        },
                        placeholder = {
                            Text(text = "Enter Email", style = MaterialTheme.typography.bodyMedium)
                        },
                        leadingIcon = {
                            Image(
                                painter = painterResource(id = R.drawable.mail),
                                contentDescription = "Text Field Icon",
                                modifier = Modifier.width(25.dp)
                            )
                        },
                        supportingText = {
                            if (emailValueError.value) {
                                Text(
                                    modifier = Modifier.fillMaxWidth(),
                                    text = "Valid email required",
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        },
                    )
                    OutlinedTextField(
                        value = phoneNumberValue.value,
                        onValueChange = {
                            phoneNumberValue.value = it
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text(text = "Phone Number")
                        },
                        placeholder = {
                            Text(text = "Enter Phone", style = MaterialTheme.typography.bodyMedium)
                        },
                        leadingIcon = {
                            Image(
                                painter = painterResource(id = R.drawable.phone),
                                contentDescription = "Text Field Icon",
                                modifier = Modifier.width(25.dp)
                            )
                        },
                        supportingText = {
                            if (phoneNumberValueError.value) {
                                Text(
                                    modifier = Modifier.fillMaxWidth(),
                                    text = "Enter valid phone number",
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )
                    OutlinedTextField(
                        value = passwordValue.value,
                        onValueChange = {
                            passwordValue.value = it
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text(text = "Password")
                        },
                        placeholder = {
                            Text(
                                text = "Enter Password",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        },
                        leadingIcon = {
                            Image(
                                painter = painterResource(id = R.drawable.password),
                                contentDescription = "Text Field Icon",
                                modifier = Modifier.width(25.dp)
                            )
                        },
                        supportingText = {
                            if (passwordValueError.value) {
                                Text(
                                    modifier = Modifier.fillMaxWidth(),
                                    text = "Password too short",
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        },
                    )
                    Button(onClick = {
                        validateFields()
                    },
                        modifier = Modifier.fillMaxWidth(),
                        content = {
                            Text(
                                text = "Register",
                                modifier = Modifier.padding(3.dp),
                                color = MaterialTheme.colorScheme.surface
                            )
                        }
                    )
                    AuthHelperMessage(
                        firstMessage = "Already have an account ?",
                        secondMessage = "Login",
                        navController,
                        authRoute = NavigationRoutes.Login.navigationRoute
                    )
                }
            }
        }
        if (savingData.value){
            ProgressIndicatorCard()
        }
    }
}