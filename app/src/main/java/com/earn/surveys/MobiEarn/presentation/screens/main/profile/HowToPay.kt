package com.earn.surveys.MobiEarn.presentation.screens.main.profile

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context.CLIPBOARD_SERVICE
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.earn.surveys.MobiEarn.R
import com.earn.surveys.MobiEarn.domain.models.SurveyPlan
import com.earn.surveys.MobiEarn.presentation.composables.components.DividerComponent

@Composable
fun HowToPay(plan: SurveyPlan, tillNumber: Int) {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(20.dp)
            )
            .padding(5.dp)
    ) {
        Row(
            modifier = Modifier
                .background(
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    shape = RoundedCornerShape(20.dp)
                )
                .padding(start = 15.dp, end = 15.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            Text(
                text = "How to pay", color = MaterialTheme.colorScheme.surface,
                style = MaterialTheme.typography.titleMedium
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row {
                Text(text = "1. ", style = MaterialTheme.typography.titleMedium)
                Text(text = "Go to M-PESA", style = MaterialTheme.typography.titleSmall)
            }
            Image(
                painter = painterResource(id = R.drawable.mpesa), contentDescription = "Mpesa",
                modifier = Modifier.height(45.dp)
            )
        }
        DividerComponent(thickness = 1.5.dp, color = MaterialTheme.colorScheme.surfaceVariant)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row {
                Text(text = "2. ", style = MaterialTheme.typography.titleMedium)
                Text(text = "Select",style = MaterialTheme.typography.titleSmall)
            }
            Text(text = "Lipa na M-Pesa", style = MaterialTheme.typography.titleMedium)
        }
        DividerComponent(thickness = 1.5.dp, color = MaterialTheme.colorScheme.surfaceVariant)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row {
                Text(text = "3. ", style = MaterialTheme.typography.titleMedium)
                Text(text = "Select",style = MaterialTheme.typography.titleSmall)
            }
            Text(text = "Buy Goods and Services", style = MaterialTheme.typography.titleMedium)
        }
        DividerComponent(thickness = 1.5.dp, color = MaterialTheme.colorScheme.surfaceVariant)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row {
                Text(text = "4. ", style = MaterialTheme.typography.titleMedium)
                Text(text = "Enter till no",style = MaterialTheme.typography.titleSmall)
            }
            Row(
                modifier = Modifier.clickable {
                    val clipboardManager = context.getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
                    val clipData: ClipData = ClipData.newPlainText("text", tillNumber.toString())
                    clipboardManager.setPrimaryClip(clipData)
                    Toast.makeText(context, "Till $tillNumber Copied", Toast.LENGTH_LONG).show()
                },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(text = tillNumber.toString(), style = MaterialTheme.typography.titleMedium)
                Text(
                    modifier = Modifier
                        .background(
                            color = MaterialTheme.colorScheme.inverseOnSurface,
                            shape = RoundedCornerShape(10.dp)
                        )
                        .padding(end = 10.dp, start = 10.dp),
                    text = "COPY",
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.surface
                )
            }

        }
        DividerComponent(thickness = 1.5.dp, color = MaterialTheme.colorScheme.surfaceVariant)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row {
                Text(text = "5. ", style = MaterialTheme.typography.titleMedium)
                Text(text = "Enter amount",style = MaterialTheme.typography.titleSmall)
            }
            Text(text = "Ksh ${plan.price}", style = MaterialTheme.typography.titleMedium)
        }
    }
}