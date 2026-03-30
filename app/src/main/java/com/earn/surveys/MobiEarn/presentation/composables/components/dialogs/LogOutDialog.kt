package com.earn.surveys.MobiEarn.presentation.composables.components.dialogs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.earn.surveys.MobiEarn.presentation.viewModels.DataStoreViewModel

@Composable
fun LogOutDialog(
    dataStoreViewModel: DataStoreViewModel = hiltViewModel()
) {

    val showDialog by dataStoreViewModel.getShowLoggedOutDialog().collectAsState(initial = false)
    if (showDialog) {
        AlertDialog(onDismissRequest = {
            dataStoreViewModel.saveShowLoggedOutDialog(false)
        },
            containerColor = MaterialTheme.colorScheme.surface,
            title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentSize(Alignment.Center)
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
                                dataStoreViewModel.saveShowLoggedOutDialog(false)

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
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Want to logout ?",
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Center

                )
                Button(
                    modifier = Modifier.fillMaxWidth().padding(top = 20.dp),
                    onClick = {
                        dataStoreViewModel.saveUserLoggedOut(true)
                        dataStoreViewModel.saveShowLoggedOutDialog(false)
                    }, colors = ButtonDefaults.buttonColors(containerColor = Color.Red)

                ) {
                    Text(
                        text = "Confirm", color = Color.White,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }

        }, confirmButton = {

        }, dismissButton = {
        })
    }
}