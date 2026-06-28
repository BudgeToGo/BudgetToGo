package com.budgettogo.app.ui.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SummaryCards(
    income: Double,
    expenses: Double
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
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
                    text = "£%.2f".format(income),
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
                    text = "£%.2f".format(expenses),
                    style = MaterialTheme.typography.titleLarge
                )
            }
        }
    }
}