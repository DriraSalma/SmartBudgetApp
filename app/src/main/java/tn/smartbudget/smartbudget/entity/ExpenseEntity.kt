package tn.smartbudget.smartbudget.entity

data class ExpenseEntity(
    val id: Int,
    val title: String,
    val amount: Double,
    val category: String,
    val date: Long,
    val budgetId: Int
)
