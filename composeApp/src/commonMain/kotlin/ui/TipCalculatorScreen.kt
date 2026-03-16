package ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import viewmodel.TipCalculatorViewModel

@Composable
fun TipCalculatorScreen(
    viewModel: TipCalculatorViewModel = viewModel { TipCalculatorViewModel() }
) {
    val uiState by viewModel.uiState.collectAsState()

    DisposableEffect(Unit) {
        println("Entrando a la composición de TipCalculatorScreen")
        onDispose {
            println("Saliendo de la composición de TipCalculatorScreen")
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Calculate Tip", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = uiState.billAmount,
            onValueChange = { viewModel.onBillAmountChange(it) },
            label = { Text("Bill Amount") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = uiState.tipPercentage,
            onValueChange = { viewModel.onTipPercentageChange(it) },
            label = { Text("Tip Percentage") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Round up tip?")
            Switch(
                checked = uiState.roundUp,
                onCheckedChange = { viewModel.onRoundUpChange(it) }
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Tip Amount: ${uiState.tipResult}",
            style = MaterialTheme.typography.displaySmall
        )
    }
}