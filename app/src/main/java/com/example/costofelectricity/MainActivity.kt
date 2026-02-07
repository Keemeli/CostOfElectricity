package com.example.costofelectricity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.costofelectricity.ui.theme.CostOfElectricityTheme
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CostOfElectricityTheme {
                Scaffold(
                    topBar = { TopBar() }
                ) { innerPadding ->
                    CostOfElectricityScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar() {
    TopAppBar(
        title = { Text("Cost of electricity") }
    )
}

@Composable
fun CostOfElectricityScreen(modifier: Modifier = Modifier) {
    var consumption by remember { mutableStateOf("") }
    var priceSlider by remember { mutableFloatStateOf(0.25f) }
    var vatReduced by remember { mutableStateOf(false) }

    // Round slider value to 2 decimal places for display
    val price = (priceSlider * 100).roundToInt() / 100.0

    // Calculate cost
    val consumptionValue = consumption.toIntOrNull() ?: 0
    val vatPercentage = if (vatReduced) 10 else 24
    val cost = price * consumptionValue
    val vat = vatPercentage / 100.0 * cost
    val payment = (cost + vat).roundToInt()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        OutlinedTextField(
            value = consumption,
            onValueChange = { consumption = it },
            label = { Text("Consumption in kWh") },
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Price/kWh ${"%.2f".format(price)}")
        }

        Slider(
            value = priceSlider,
            onValueChange = { priceSlider = it },
            valueRange = 0.04f..0.5f,
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = vatReduced,
                onCheckedChange = { vatReduced = it }
            )
            Text("VAT 10%")
        }

        Surface(
            tonalElevation = 4.dp,
            shape = androidx.compose.foundation.shape.RoundedCornerShape(4.dp)
        ) {
            Text(
                text = "${payment}\u20AC",
                fontSize = 24.sp,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }
    }
}
