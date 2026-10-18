
package com.example.paymentapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MainScreen()
        }
    }
}

@Composable
fun MainScreen() {

    val context = LocalContext.current

    var hours by remember { mutableStateOf("") }
    var rate by remember { mutableStateOf("") }
    var taxRate by remember { mutableStateOf("") }

    var pay by remember { mutableStateOf(0.0) }
    var overtimePay by remember { mutableStateOf(0.0) }
    var totalPay by remember { mutableStateOf(0.0) }
    var tax by remember { mutableStateOf(0.0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(
                top = 70.dp,
                start = 15.dp,
                end = 15.dp,
                bottom = 20.dp
            ),
        verticalArrangement = Arrangement.spacedBy(15.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Pay Calculator")

        OutlinedTextField(
            value = hours,
            onValueChange = {
                hours = it
                pay = 0.0
                overtimePay = 0.0
                totalPay = 0.0
                tax = 0.0
            },
            label = { Text("Hours Worked") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )

        OutlinedTextField(
            value = rate,
            onValueChange = {
                rate = it
                pay = 0.0
                overtimePay = 0.0
                totalPay = 0.0
                tax = 0.0
            },
            label = { Text("Hourly Rate") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )

        OutlinedTextField(
            value = taxRate,
            onValueChange = {
                taxRate = it
                pay = 0.0
                overtimePay = 0.0
                totalPay = 0.0
                tax = 0.0
            },
            label = { Text("Tax Rate (example: 0.15)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )

        Button(
            onClick = {
                val h = hours.toDoubleOrNull() ?: 0.0
                val r = rate.toDoubleOrNull() ?: 0.0
                val t = taxRate.toDoubleOrNull() ?: 0.0

                if (h <= 40) {
                    pay = h * r
                    overtimePay = 0.0
                } else {
                    pay = 40 * r
                    overtimePay = (h - 40) * r * 1.5
                }

                totalPay = pay + overtimePay
                tax = pay * t
            }
        ) {
            Text("Calculate")
        }

        Text("Pay: $${"%.2f".format(pay)}")
        Text("Overtime Pay: $${"%.2f".format(overtimePay)}")
        Text("Total Pay: $${"%.2f".format(totalPay)}")
        Text("Tax: $${"%.2f".format(tax)}")

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                val intent = Intent(context, AboutActivity::class.java)
                context.startActivity(intent)
            }
        ) {
            Text("About me")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    MainScreen()
}
