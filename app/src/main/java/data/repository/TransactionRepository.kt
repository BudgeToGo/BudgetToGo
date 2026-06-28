package com.budgettogo.app.data.repository

import androidx.compose.runtime.mutableStateListOf
import com.budgettogo.app.data.Transaction

object TransactionRepository {

    val transactions = mutableStateListOf<Transaction>()

    fun addTransaction(transaction: Transaction) {
        transactions.add(transaction)
    }
}