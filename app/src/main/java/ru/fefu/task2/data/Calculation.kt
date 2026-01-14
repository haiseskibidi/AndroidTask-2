package ru.fefu.task2.data

import java.util.UUID

data class Calculation(
    val id: String = UUID.randomUUID().toString(),
    val total: Double,
    val people: Int,
    val tipPercent: Double = 10.0,
    val timestamp: Long = System.currentTimeMillis()
) {
    val tipAmount: Double get() = total * (tipPercent / 100)
    val totalWithTip: Double get() = total + tipAmount
    val perPerson: Double get() = if (people > 0) totalWithTip / people else 0.0
}
