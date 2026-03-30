package com.earn.surveys.MobiEarn.presentation.screens.main.earnings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.earn.surveys.MobiEarn.presentation.viewModels.RoomDatabaseViewModel


@Composable
fun PaymentMethod(
    roomDatabaseViewModel: RoomDatabaseViewModel = hiltViewModel()
) {
    val paymentDetails by roomDatabaseViewModel.getPaymentDetails().collectAsState(initial = null)
    paymentDetails?.let { payment ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            Row {
                Text(text = "Payment Method : ", style = MaterialTheme.typography.titleMedium)
                Text(text = payment.paymentMethod)
//                Image(
//                    painter = painterResource(id = R.drawable.mpesa), contentDescription = "Method",
//                    modifier = Modifier
//                        .width(150.dp)
//                        .height(30.dp)
//                )
            }
            Row {
                Text(text = "M-PESA Name : ", style = MaterialTheme.typography.titleMedium)
                Text(text = payment.name)
            }
            Row {
                Text(text = "M-PESA Number : ", style = MaterialTheme.typography.titleMedium)
                Text(text = payment.phone)
            }
        }
    }
}