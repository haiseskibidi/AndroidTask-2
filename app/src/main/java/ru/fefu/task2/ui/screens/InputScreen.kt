package ru.fefu.task2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun InputScreen(onCalculate: (Double, Int) -> Unit) {
    var totalText by remember { mutableStateOf("") }
    var peopleText by remember { mutableStateOf("") }

    val total = totalText.toDoubleOrNull()
    val people = peopleText.toIntOrNull()
    val isValid = total != null && total > 0 && people != null && people > 0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Введите данные",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = totalText,
            onValueChange = { totalText = it },
            label = { Text("Сумма счёта") },
            prefix = { Text("₽ ") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium
        )
        
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = peopleText,
            onValueChange = { peopleText = it },
            label = { Text("Количество гостей") },
            suffix = { Text("чел.") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium
        )

        Spacer(modifier = Modifier.height(48.dp))

        Button(
            onClick = { if (isValid) onCalculate(total!!, people!!) },
            enabled = isValid,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = MaterialTheme.shapes.large,
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
        ) {
            Text("Рассчитать", style = MaterialTheme.typography.titleMedium)
        }
    }
}