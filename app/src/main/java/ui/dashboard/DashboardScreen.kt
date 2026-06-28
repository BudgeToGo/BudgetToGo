package com.budgettogo.app.ui.dashboard

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.*
import com.budgettogo.app.ui.transactions.AddTransactionScreen
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DashboardScreen() {

    var showAddScreen by remember {
        mutableStateOf(false)
    }

    if (showAddScreen) {
        AddTransactionScreen(
            onClose = {
                showAddScreen = false
            }
        )
        return
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    showAddScreen = true
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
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

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Text("Current Balance")

                        Text(
                            "£0.00",
                            fontSize = 34.sp
                        )
                    }
                }

            }

            item {

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    Card(
                        modifier = Modifier.weight(1f)
                    ) {

                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            Text("Income")

                            Text(
                                "£0.00",
                                style = MaterialTheme.typography.titleLarge
                            )
                        }
                    }

                    Card(
                        modifier = Modifier.weight(1f)
                    ) {

                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            Text("Expenses")

                            Text(
                                "£0.00",
                                style = MaterialTheme.typography.titleLarge
                            )
                        }
                    }
                }

            }

            item {

                Text(
                    "Recent Transactions",
                    style = MaterialTheme.typography.titleLarge
                )

            }

            item {

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Text(
                        "No transactions yet",
                        modifier = Modifier.padding(20.dp)
                    )

                }

            }

        }
    }
}