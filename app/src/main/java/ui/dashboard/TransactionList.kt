package com.budgettogo.app.ui.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.budgettogo.app.data.Transaction

@Composable
fun TransactionList(
    transactions: List<Transaction>
) {

    if (transactions.isEmpty()) {

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "No transactions yet",
                modifier = Modifier.padding(20.dp)
            )
        }

    } else {

        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            transactions.forEach { transaction ->

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Column {

                            Text(transaction.title)

                            if (transaction.description.isNotBlank()) {
                                Text(
                                    text = transaction.description,
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }

                        val sign = if (transaction.isIncome) "+" else "-"

                        Text(
                            text = "$sign£%.2f".format(transaction.amount)
                        )
                    }
                }
            }
        }
    }
}