package com.budgettogo.app.data

data class Transaction(
    val id: Long = System.currentTimeMillis(),
    val title: String,
    val amount: Double,
    val description: String,
    val isIncome: Boolean
)