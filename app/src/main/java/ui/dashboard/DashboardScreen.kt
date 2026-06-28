package com.budgettogo.app.ui.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.budgettogo.app.data.repository.TransactionRepository
import com.budgettogo.app.ui.transactions.AddTransactionScreen

@Composable
fun DashboardScreen() {

    var showAddScreen by remember {
        mutableStateOf(false)
    }

    if (showAddScreen) {
        AddTransactionScreen(
            onSave = {
                showAddScreen = false
            }
        )
        return
    }

    val transactions = TransactionRepository.transactions

    val income = transactions
        .filter { it.isIncome }
        .sumOf { it.amount }

    val expenses = transactions
        .filter { !it.isIncome }
        .sumOf { it.amount }

    val balance = income - expenses

    Scaffold(

        floatingActionButton = {

            FloatingActionButton(
                onClick = {
                    showAddScreen = true
                }
            ) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = "Add Transaction"
                )
            }

        }

    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            item {

                Text(
                    text = "Budget To Go",
                    style = MaterialTheme.typography.headlineMedium
                )

            }

            item {
                BalanceCard(balance)
            }

            item {
                SummaryCards(
                    income = income,
                    expenses = expenses
                )
            }

            item {

                Text(
                    text = "Recent Transactions",
                    style = MaterialTheme.typography.titleLarge
                )

            }

            item {
                TransactionList(transactions)
            }

        }

    }

}