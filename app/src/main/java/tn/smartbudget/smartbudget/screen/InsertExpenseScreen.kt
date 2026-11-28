package tn.smartbudget.smartbudget.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavKey
import tn.smartbudget.smartbudget.R
import tn.smartbudget.smartbudget.entity.ExpenseEntity

object InsertExpenseRoute : NavKey

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InsertExpenseScreen(
    budget: Double,
    expenses: List<ExpenseEntity>,
    onAddExpense: (ExpenseEntity) -> Unit,
    onNavigateBack: () -> Unit
) {
    var title by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("50% Needs (Besoins)") }
    var expanded by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var warningMessage by remember { mutableStateOf<String?>(null) }

    val categories = listOf(
        "50% Needs (Besoins)",
        "30% Wants (Loisirs)",
        "20% Savings (Épargne)",
        "Autre (Général)"
    )

    val totalExpenses = expenses.sumOf { it.amount }
    val remainingBudget = budget - totalExpenses

    // Envelope limits & spent calculation
    val essentielTotal = budget * 0.5
    val loisirTotal = budget * 0.3
    val epargneTotal = budget * 0.2

    val essentielSpent = expenses.filter { 
        val cat = it.category.lowercase()
        cat.contains("need") || cat.contains("besoin") || cat.contains("50")
    }.sumOf { it.amount }

    val loisirSpent = expenses.filter { 
        val cat = it.category.lowercase()
        cat.contains("want") || cat.contains("loisir") || cat.contains("30")
    }.sumOf { it.amount }

    val epargneSpent = expenses.filter { 
        val cat = it.category.lowercase()
        cat.contains("save") || cat.contains("épargne") || cat.contains("epargne") || cat.contains("20")
    }.sumOf { it.amount }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAF9EE))
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent,
                        titleContentColor = Color(0xFF27548A)
                    ),
                    title = { Text(stringResource(R.string.add_expense), fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = onNavigateBack) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = Color(0xFF27548A)
                            )
                        }
                    }
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Remaining budget indicator card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF78C841)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = stringResource(R.string.remaining_available_budget), color = Color.White, fontSize = 14.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = "$remainingBudget DT", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    }
                }

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it; errorMessage = null },
                    label = { Text(stringResource(R.string.expense_title)) },
                    placeholder = { Text("ex: Courses, Restaurant...") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF78C841),
                        unfocusedBorderColor = Color.Gray
                    ),
                    singleLine = true
                )

                OutlinedTextField(
                    value = amount,
                    onValueChange = { 
                        if (it.all { char -> char.isDigit() || char == '.' }) { 
                            amount = it
                            errorMessage = null
                            val amountD = it.toDoubleOrNull() ?: 0.0
                            val isNeed = category.contains("50") || category.contains("Need") || category.contains("Besoins")
                            val isWant = category.contains("30") || category.contains("Want") || category.contains("Loisirs")
                            val isSave = category.contains("20") || category.contains("Save") || category.contains("Épargne")
                            val limit = when { isNeed -> essentielTotal; isWant -> loisirTotal; isSave -> epargneTotal; else -> budget }
                            val spent = when { isNeed -> essentielSpent; isWant -> loisirSpent; isSave -> epargneSpent; else -> 0.0 }
                            if (amountD > (limit - spent)) {
                                warningMessage = "⚠️ Attention : Cette dépense dépasse l'enveloppe de cette catégorie. Elle sera enregistrée pour générer des recommandations le mois prochain."
                            } else {
                                warningMessage = null
                            }
                        } 
                    },
                    label = { Text(stringResource(R.string.amount_dt)) },
                    placeholder = { Text("0.00") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF78C841),
                        unfocusedBorderColor = Color.Gray
                    ),
                    singleLine = true
                )

                // Category Dropdown Selection
                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = !expanded },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = category,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text(stringResource(R.string.category)) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF78C841),
                            unfocusedBorderColor = Color.Gray
                        )
                    )

                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        categories.forEach { selectionOption ->
                            DropdownMenuItem(
                                text = { Text(selectionOption) },
                                onClick = {
                                    category = selectionOption
                                    expanded = false
                                    // re-evaluate warning
                                    val amountD = amount.toDoubleOrNull() ?: 0.0
                                    val isNeed = category.contains("50") || category.contains("Need") || category.contains("Besoins")
                                    val isWant = category.contains("30") || category.contains("Want") || category.contains("Loisirs")
                                    val isSave = category.contains("20") || category.contains("Save") || category.contains("Épargne")
                                    val limit = when { isNeed -> essentielTotal; isWant -> loisirTotal; isSave -> epargneTotal; else -> budget }
                                    val spent = when { isNeed -> essentielSpent; isWant -> loisirSpent; isSave -> epargneSpent; else -> 0.0 }
                                    if (amountD > (limit - spent)) {
                                        warningMessage = "⚠️ Attention : Cette dépense dépasse l'enveloppe de cette catégorie. Elle sera enregistrée pour générer des recommandations le mois prochain."
                                    } else {
                                        warningMessage = null
                                    }
                                }
                            )
                        }
                    }
                }

                if (warningMessage != null) {
                    Text(
                        text = warningMessage!!,
                        color = Color(0xFFF97A00),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                if (errorMessage != null) {
                    Text(
                        text = errorMessage!!,
                        color = Color.Red,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                Spacer(modifier = Modifier.weight(1.0f))

                Button(
                    onClick = {
                        val amountDouble = amount.toDoubleOrNull() ?: 0.0
                        when {
                            title.isBlank() -> {
                                errorMessage = "Veuillez saisir un titre."
                            }
                            amountDouble <= 0 -> {
                                errorMessage = "Veuillez saisir un montant valide supérieur à 0."
                            }
                            amountDouble > remainingBudget -> {
                                errorMessage = "Impossible d'ajouter : Le montant (${amountDouble} DT) dépasse votre budget global restant (${remainingBudget} DT)."
                            }
                            else -> {
                                val newExpense = ExpenseEntity(
                                    id = (0..Int.MAX_VALUE).random(),
                                    title = title,
                                    amount = amountDouble,
                                    category = category,
                                    date = System.currentTimeMillis(),
                                    budgetId = 1
                                )
                                onAddExpense(newExpense)
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF78C841)),
                    enabled = title.isNotBlank() && amount.isNotBlank() && amount.toDoubleOrNull() != null
                ) {
                    Text(stringResource(R.string.save_expense), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
