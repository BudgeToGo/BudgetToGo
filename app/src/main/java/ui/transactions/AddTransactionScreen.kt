package com.budgettogo.app.ui.transactions

import com.budgettogo.app.data.Transaction
import com.budgettogo.app.data.repository.TransactionRepository
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AddTransactionScreen(
    onSave: () -> Unit
    ) {

    var isIncome by remember { mutableStateOf(false) }
    var title by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Add Transaction",
            style = MaterialTheme.typography.headlineMedium
        )
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Amount") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            Button(
                onClick = { isIncome = true }
            ) {
                Text("Income")
            }

            Button(
                onClick = { isIncome = false }
            ) {
                Text("Expense")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {

                if (title.isNotBlank() && amount.isNotBlank()) {

                    TransactionRepository.addTransaction(
                        Transaction(
                            title = title,
                            amount = amount.toDoubleOrNull() ?: 0.0,
                            description = description,
                            isIncome = isIncome
                        )
                    )

                    onSave()
                }

            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save")
        }
    }
}