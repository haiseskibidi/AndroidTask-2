package ru.fefu.task2.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import ru.fefu.task2.data.Calculation

class SplitViewModel : ViewModel() {
    private val _history = MutableStateFlow<List<Calculation>>(emptyList())
    val history: StateFlow<List<Calculation>> = _history.asStateFlow()

    private val _currentCalculation = MutableStateFlow<Calculation?>(null)
    val currentCalculation: StateFlow<Calculation?> = _currentCalculation.asStateFlow()

    fun calculate(total: Double, people: Int, tipPercent: Double = 10.0): String {
        val calculation = Calculation(total = total, people = people, tipPercent = tipPercent)
        _history.value = (listOf(calculation) + _history.value).take(5)
        _currentCalculation.value = calculation
        return calculation.id
    }

    fun getCalculationById(id: String): Calculation? {
        return _history.value.find { it.id == id }
    }

    fun reset() {
        _currentCalculation.value = null
    }
}
