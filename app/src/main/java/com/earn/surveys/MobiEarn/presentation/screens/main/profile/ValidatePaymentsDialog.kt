package com.earn.surveys.MobiEarn.presentation.screens.main.profile

import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import co.yml.charts.common.extensions.isNotNull
import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.domain.models.SurveyPlan
import com.earn.surveys.MobiEarn.presentation.composables.components.ProgressIndicatorCard
import com.earn.surveys.MobiEarn.presentation.screens.navigation.NavigationRoutes
import com.earn.surveys.MobiEarn.presentation.viewModels.DataStoreViewModel
import com.earn.surveys.MobiEarn.presentation.viewModels.RoomDatabaseViewModel
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

@Composable
fun ValidatePaymentsDialog(
    selectedPlan: SurveyPlan,
    planIndex: Int,
    tillName: String,
    navController: NavController,
    dataRepositoryViewModel: DataStoreViewModel = hiltViewModel(),
    roomDatabaseViewModel: RoomDatabaseViewModel = hiltViewModel(),
) {
    val email by dataRepositoryViewModel.getUserEmail().collectAsState(initial = "")
    val users by roomDatabaseViewModel.getUser(email).collectAsState(initial = emptyList())
    val context = LocalContext.current
    val showManuallyVerifyDialogViewModelState by dataRepositoryViewModel.getShowPaymentDialog()
        .collectAsState(
            initial = false
        )
    val packageAmount = selectedPlan.price.replace(",", "").toInt()
    val mpesaCodeViewModelState by dataRepositoryViewModel.getMpesaCode()
        .collectAsState(initial = "DSGHTRD453")
    val mpesaMessage = remember { mutableStateOf("") }
    val mpesaMessageError = remember { mutableStateOf(false) }
    val errorMessage = remember {
        mutableStateOf("")
    }
    val code = remember {
        mutableStateOf("")
    }
    val amountToDisplay = remember {
        mutableStateOf("")
    }

    val showMessageDetails = remember {
        mutableStateOf(false)
    }

    val amountToSave = remember {
        mutableStateOf(0)
    }

    val textFieldReadOnly = remember {
        mutableStateOf(false)
    }

    val startToSave = remember {
        mutableStateOf(false)
    }

    if (startToSave.value) {
        LaunchedEffect(Unit) {
            delay(3.seconds)
            if (users.isNotEmpty()) {
                val user = users[0]
                dataRepositoryViewModel.saveMpesaCode(code.value)
                user.accountPlan = planIndex
                roomDatabaseViewModel.upsertUser(user)
                dataRepositoryViewModel.saveShowPaymentDialog(false)
                startToSave.value = false
                Toast.makeText(context, "Subscribed to package successfully", Toast.LENGTH_LONG)
                    .show()
                navController.popBackStack(NavigationRoutes.PaymentsScreen.navigationRoute, true)
                navController.popBackStack(NavigationRoutes.Plans.navigationRoute, true)
            }

        }
    }

    if (mpesaMessage.value.length > 30) {
        val mString = mpesaMessage.value.split(" ").toTypedArray()
        code.value = mString[0]
        amountToDisplay.value = mString[2]
        val amountInStringWithDouble = mString[2].substringAfterLast("Ksh")
        amountToSave.value = amountInStringWithDouble.replace(",","").toDouble().toInt()
        showMessageDetails.value = true
        textFieldReadOnly.value = true
    }
    Button(
        onClick = {
            dataRepositoryViewModel.saveShowPaymentDialog(true)
        },
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(
            text = "Validate Payments",
            color = MaterialTheme.colorScheme.surface,
            style = MaterialTheme.typography.titleMedium
        )
    }

    fun getMpesaMessageFromClipBoard() {
        val clipboardManager =
            context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        if (clipboardManager.primaryClip.isNotNull()) {
            val item = clipboardManager.primaryClip!!.getItemAt(0)
            mpesaMessage.value = item.text.toString()
        } else {
            Toast.makeText(context, "No message copied to clipboard", Toast.LENGTH_LONG).show()
        }
    }

    fun saveDetails() {
        if (code.value == mpesaCodeViewModelState) {
            mpesaMessageError.value = true
            errorMessage.value = "Provide valid M-PESA message"
            return
        } else {
            mpesaMessageError.value = false
            errorMessage.value = ""
        }

        if (!mpesaMessage.value.contains(tillName)) {
            mpesaMessageError.value = true
            errorMessage.value = "Provide valid M-PESA message"
            return
        } else {
            mpesaMessageError.value = false
            errorMessage.value = ""
        }


        if (amountToSave.value != packageAmount) {
            mpesaMessageError.value = true
            errorMessage.value = "Provide valid M-PESA message"
            return
        } else {
            mpesaMessageError.value = false
            errorMessage.value = ""
        }

        if (code.value.length < 10) {
            mpesaMessageError.value = true
            errorMessage.value = "Provide valid M-PESA message"
            return
        } else {
            mpesaMessageError.value = false
            errorMessage.value = ""
        }

        startToSave.value = true
    }

    if (showManuallyVerifyDialogViewModelState) {
        AlertDialog(
            containerColor = MaterialTheme.colorScheme.surface,
            onDismissRequest = {},
            title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier
                        .weight(4F)
                        .fillMaxWidth()
                ) {
                    Text(
                        text = "Validate Payments",
                        style = MaterialTheme.typography.titleMedium,
                    )
                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentSize(Alignment.Center)
                        .weight(1F)
                ) {
                    Box(
                        modifier = Modifier
                            .size(35.dp)
                            .clip(shape = CircleShape)
                            .background(MaterialTheme.colorScheme.primary),
                        contentAlignment = Alignment.Center
                    ) {
                        IconButton(
                            onClick = {
                                dataRepositoryViewModel.saveShowPaymentDialog(false)
                            }, modifier = Modifier
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Close Icon",
                                tint = MaterialTheme.colorScheme.surface
                            )
                        }
                    }

                }
            }
        }, text = {
            Box(
                contentAlignment = Alignment.Center
            ) {
                Column {
                    Text(
                        text = "Copy the entire confirmation message you received from M-PESA and paste in the text field below then click verify button",
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Button(modifier = Modifier.fillMaxWidth(), onClick = {
                        getMpesaMessageFromClipBoard()
                    }) {
                        Text(
                            text = "CLICK TO PASTE",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.surface
                        )
                    }

                    if (showMessageDetails.value) {
                        Row {
                            Text(
                                text = "MESSAGE CODE",
                                modifier = Modifier.padding(5.dp),
                                style = MaterialTheme.typography.titleSmall
                            )
                            Row(
                                modifier = Modifier
                                    .clip(shape = RoundedCornerShape(10.dp))
                                    .background(color = MaterialTheme.colorScheme.primary)
                                    .padding(5.dp)
                            ) {
                                Text(
                                    text = code.value,
                                    color = MaterialTheme.colorScheme.surface,
                                    style = MaterialTheme.typography.titleSmall
                                )
                            }

                        }
                        Row(
                            modifier = Modifier.padding(top = 10.dp)
                        ) {
                            Text(
                                text = "AMOUNT TO DEPOSIT",
                                modifier = Modifier.padding(5.dp),
                                style = MaterialTheme.typography.titleSmall
                            )
                            Row(
                                modifier = Modifier
                                    .clip(shape = RoundedCornerShape(10.dp))
                                    .background(color = MaterialTheme.colorScheme.primary)
                                    .padding(5.dp)
                            ) {
                                Text(
                                    text = amountToDisplay.value,
                                    color = MaterialTheme.colorScheme.surface,
                                    style = MaterialTheme.typography.titleSmall
                                )
                            }

                        }
                    }

                    Text(
                        text = errorMessage.value, color = MaterialTheme.colorScheme.error
                    )

                    OutlinedTextField(value = mpesaMessage.value,
                        onValueChange = { mpesaMessage.value = it },
                        modifier = Modifier.defaultMinSize(minHeight = 200.dp),
                        readOnly = textFieldReadOnly.value,
                        label = { Text(text = "M-PESA message") },
                        isError = mpesaMessageError.value,
                        supportingText = {
                            if (mpesaMessageError.value) {
                                Text(
                                    modifier = Modifier.fillMaxWidth(),
                                    text = "Valid M-PESA message required",
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        },
                        leadingIcon = {
                            Icon(
                                painter = painterResource(id = R.drawable.message_24),
                                contentDescription = "Message Icon"
                            )
                        })
                }
                if (startToSave.value) {
                    ProgressIndicatorCard()
                }
            }

        }, confirmButton = {
            Button(modifier = Modifier.fillMaxWidth(), onClick = {
                saveDetails()
            }) {
                Text(
                    text = "VERIFY",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.surface
                )
            }
        }, dismissButton = {

        }

        )
    }
}