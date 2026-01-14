package ru.fefu.task2.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.fefu.task2.data.Calculation
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun HistoryScreen(history: List<Calculation>, onCalculationClick: (String) -> Unit, onBack: () -> Unit) {
    val dateFormat = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault())

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(text = "История", style = MaterialTheme.typography.headlineMedium)
            TextButton(onClick = onBack) { Text("Назад") }
        }
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn {
            items(history) { calc ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { onCalculationClick(calc.id) }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "Сумма: ${calc.total}")
                        Text(text = "С каждого: ${String.format("%.2f", calc.perPerson)}")
                        Text(
                            text = dateFormat.format(Date(calc.timestamp)),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}