package tn.smartbudget.smartbudget

import android.content.Context
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import tn.smartbudget.smartbudget.entity.ExpenseEntity
import tn.smartbudget.smartbudget.screen.HomeRouting
import tn.smartbudget.smartbudget.screen.HomeScreen
import tn.smartbudget.smartbudget.screen.InsertBudegetRoute
import tn.smartbudget.smartbudget.screen.InsertBudegetScreen
import tn.smartbudget.smartbudget.screen.InsertExpenseRoute
import tn.smartbudget.smartbudget.screen.InsertExpenseScreen
import tn.smartbudget.smartbudget.ui.theme.SmartBudgetTheme

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        val sharedPref = getSharedPreferences("SmartBudgetPrefs", Context.MODE_PRIVATE)
        //val savedBudget = sharedPref.getString("budget_value", null)
        val savedBudget = null

        setContent {
            SmartBudgetTheme {
                Scaffold(modifier = Modifier

                    .fillMaxSize()) { padding ->
                    val backStack = remember { 
                        mutableStateListOf<Any>(
                            if (savedBudget != null) HomeRouting(savedBudget) else InsertBudegetRoute
                        ) 
                    }
                    val expenses = remember { mutableStateListOf<ExpenseEntity>()}


                    NavDisplay(
                        backStack = backStack,
                        onBack = { backStack.removeLastOrNull() },
                        entryProvider = entryProvider {
                            entry<InsertBudegetRoute> {
                                InsertBudegetScreen(padding) { budget ->
                                    sharedPref.edit().putString("budget_value", budget).apply()
                                    backStack.clear()
                                    backStack.add(HomeRouting(budget))
                                }
                            }

                            entry<HomeRouting> { value ->
                                HomeScreen(

                                    budget = value.budget,
                                    expenses = expenses,
                                    onClick = {
                                        backStack.add(InsertExpenseRoute)
                                    },

                                )
                            }
                            entry<InsertExpenseRoute> {
                                InsertExpenseScreen(
                                    onAddExpense = { expense ->
                                        expenses.add(expense)
                                        backStack.removeLastOrNull()
                                    },
                                    onNavigateBack = {
                                        backStack.removeLastOrNull()
                                    }

                                )
                            }



                        }
                    )
                }
            }
        }
    }
}
