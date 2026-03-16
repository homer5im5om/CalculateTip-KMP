package viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.math.ceil

data class TipUiState(
    val billAmount: String = "",
    val tipPercentage: String = "",
    val roundUp: Boolean = false,
    val tipResult: String = "$0.00"
)

class TipCalculatorViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(TipUiState())
    val uiState: StateFlow<TipUiState> = _uiState.asStateFlow()

    fun onBillAmountChange(value: String) {
        _uiState.update { it.copy(billAmount = value) }
        recalculateTip()
    }

    fun onTipPercentageChange(value: String) {
        _uiState.update { it.copy(tipPercentage = value) }
        recalculateTip()
    }

    fun onRoundUpChange(enabled: Boolean) {
        _uiState.update { it.copy(roundUp = enabled) }
        recalculateTip()
    }

    private fun recalculateTip() {
        val amount = _uiState.value.billAmount.toDoubleOrNull() ?: 0.0
        val tipPercent = _uiState.value.tipPercentage.toDoubleOrNull() ?: 15.0

        var tip = (tipPercent / 100) * amount
        if (_uiState.value.roundUp) {
            tip = ceil(tip)
        }

        val tipRounded = (tip * 100).toInt() / 100.0
        _uiState.update { it.copy(tipResult = "$${tipRounded}") }
    }

    override fun onCleared() {
        super.onCleared()
        println("ViewModel destruido: onCleared() ejecutado exitosamente.")
    }
}