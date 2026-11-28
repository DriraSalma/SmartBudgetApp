package tn.smartbudget.smartbudget

import android.app.Activity
import android.content.Context
import android.content.res.Configuration
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject
import java.util.Locale
import tn.smartbudget.smartbudget.R
import tn.smartbudget.smartbudget.entity.ExpenseEntity
import tn.smartbudget.smartbudget.screen.ExpensesListRoute
import tn.smartbudget.smartbudget.screen.ExpensesListScreen
import tn.smartbudget.smartbudget.screen.HomeRouting
import tn.smartbudget.smartbudget.screen.HomeScreen
import tn.smartbudget.smartbudget.screen.InsertBudegetRoute
import tn.smartbudget.smartbudget.screen.InsertBudegetScreen
import tn.smartbudget.smartbudget.screen.InsertExpenseRoute
import tn.smartbudget.smartbudget.screen.InsertExpenseScreen
import tn.smartbudget.smartbudget.screen.LoginRoute
import tn.smartbudget.smartbudget.screen.LoginScreen
import tn.smartbudget.smartbudget.screen.RegisterRoute
import tn.smartbudget.smartbudget.screen.RegisterScreen
import tn.smartbudget.smartbudget.ui.theme.SmartBudgetTheme

class MainActivity : ComponentActivity() {

    override fun attachBaseContext(newBase: Context) {
        val prefs = newBase.getSharedPreferences("SmartBudgetPrefs", MODE_PRIVATE)
        val lang = prefs.getString("app_language", "fr") ?: "fr"
        val locale = Locale(lang)
        Locale.setDefault(locale)
        val config = Configuration(newBase.resources.configuration)
        config.setLocale(locale)
        config.setLayoutDirection(locale)
        val context = newBase.createConfigurationContext(config)
        super.attachBaseContext(context)
    }

    private fun setAppLanguage(context: Context, langCode: String) {
        val prefs = context.getSharedPreferences("SmartBudgetPrefs", MODE_PRIVATE)
        prefs.edit().putString("app_language", langCode).apply()

        val locale = Locale(langCode)
        Locale.setDefault(locale)
        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)
        config.setLayoutDirection(locale)
        context.resources.updateConfiguration(config, context.resources.displayMetrics)

        if (context is Activity) {
            context.recreate()
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        val sharedPref = getSharedPreferences("SmartBudgetPrefs", MODE_PRIVATE)
        val loggedInUser = sharedPref.getString("logged_in_user", null)
        val savedBudget = sharedPref.getString("budget_value", null)
        val currentLang = sharedPref.getString("app_language", "fr") ?: "fr"

        setContent {
            SmartBudgetTheme {
                val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
                val scope = rememberCoroutineScope()

                val startRoute: Any = when {
                    loggedInUser == null -> LoginRoute
                    savedBudget != null -> HomeRouting(savedBudget)
                    else -> InsertBudegetRoute
                }

                val backStack = remember { 
                    mutableStateListOf<Any>(startRoute) 
                }
                val initialExpenses = remember { loadExpenses(this@MainActivity) }
                val expenses = remember { mutableStateListOf<ExpenseEntity>().apply { addAll(initialExpenses) } }

                val isLogged = backStack.lastOrNull() !is LoginRoute && backStack.lastOrNull() !is RegisterRoute
                val userFullName = getUserFullName(this@MainActivity, loggedInUser)

                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        if (isLogged) {
                            ModalDrawerSheet(
                                drawerContainerColor = Color(0xFFFAF9EE)
                            ) {
                                Spacer(modifier = Modifier.height(32.dp))
                                Text(
                                    text = stringResource(R.string.app_name),
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF27548A),
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                                )
                                Text(
                                    text = userFullName,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF78C841),
                                    modifier = Modifier.padding(horizontal = 16.dp)
                                )
                                Text(
                                    text = loggedInUser ?: "",
                                    fontSize = 12.sp,
                                    color = Color.Gray,
                                    modifier = Modifier.padding(horizontal = 16.dp).padding(bottom = 16.dp)
                                )
                                HorizontalDivider(color = Color.LightGray)
                                Spacer(modifier = Modifier.height(12.dp))

                                NavigationDrawerItem(
                                    icon = { Icon(Icons.Default.Home, contentDescription = "Home", tint = Color(0xFF27548A)) },
                                    label = { Text(stringResource(R.string.dashboard), fontWeight = FontWeight.Bold, color = Color(0xFF27548A)) },
                                    selected = backStack.lastOrNull() is HomeRouting,
                                    onClick = {
                                        scope.launch { drawerState.close() }
                                        val currentBudget = sharedPref.getString("budget_value", null)
                                        if (currentBudget != null && backStack.lastOrNull() !is HomeRouting) {
                                            backStack.clear()
                                            backStack.add(HomeRouting(currentBudget))
                                        }
                                    }
                                )
                                NavigationDrawerItem(
                                    icon = { Icon(Icons.Default.Add, contentDescription = "Add Expense", tint = Color(0xFF78C841)) },
                                    label = { Text(stringResource(R.string.add_expense), fontWeight = FontWeight.Bold, color = Color(0xFF27548A)) },
                                    selected = backStack.lastOrNull() is InsertExpenseRoute,
                                    onClick = {
                                        scope.launch { drawerState.close() }
                                        if (backStack.lastOrNull() !is InsertExpenseRoute) {
                                            backStack.add(InsertExpenseRoute)
                                        }
                                    }
                                )
                                NavigationDrawerItem(
                                    icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = "Expenses List", tint = Color(0xFFF97A00)) },
                                    label = { Text(stringResource(R.string.expenses_management), fontWeight = FontWeight.Bold, color = Color(0xFF27548A)) },
                                    selected = backStack.lastOrNull() is ExpensesListRoute,
                                    onClick = {
                                        scope.launch { drawerState.close() }
                                        if (backStack.lastOrNull() !is ExpensesListRoute) {
                                            backStack.add(ExpensesListRoute)
                                        }
                                    }
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                HorizontalDivider(color = Color.LightGray)
                                Spacer(modifier = Modifier.height(8.dp))

                                NavigationDrawerItem(
                                    icon = { Icon(Icons.Default.Settings, contentDescription = "Budget Settings", tint = Color.Gray) },
                                    label = { Text(stringResource(R.string.update_budget), fontWeight = FontWeight.Bold, color = Color(0xFF27548A)) },
                                    selected = false,
                                    onClick = {
                                        scope.launch { drawerState.close() }
                                        sharedPref.edit().remove("budget_value").apply()
                                        expenses.clear()
                                        saveExpenses(this@MainActivity, emptyList())
                                        backStack.clear()
                                        backStack.add(InsertBudegetRoute)
                                    }
                                )

                                // Language Switcher Section in Sidebar
                                Spacer(modifier = Modifier.height(8.dp))
                                HorizontalDivider(color = Color.LightGray)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = stringResource(R.string.language),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Gray,
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 2.dp)
                                )
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 8.dp),
                                    horizontalArrangement = Arrangement.SpaceEvenly
                                ) {
                                    TextButton(onClick = { setAppLanguage(this@MainActivity, "fr") }) {
                                        Text("Fr 🇫🇷", fontWeight = if (currentLang == "fr") FontWeight.Bold else FontWeight.Normal, color = if (currentLang == "fr") Color(0xFF78C841) else Color(0xFF27548A))
                                    }
                                    TextButton(onClick = { setAppLanguage(this@MainActivity, "en") }) {
                                        Text("En 🇬🇧", fontWeight = if (currentLang == "en") FontWeight.Bold else FontWeight.Normal, color = if (currentLang == "en") Color(0xFF78C841) else Color(0xFF27548A))
                                    }
                                    TextButton(onClick = { setAppLanguage(this@MainActivity, "ar") }) {
                                        Text("عربي 🇸🇦", fontWeight = if (currentLang == "ar") FontWeight.Bold else FontWeight.Normal, color = if (currentLang == "ar") Color(0xFF78C841) else Color(0xFF27548A))
                                    }
                                }

                                Spacer(modifier = Modifier.height(4.dp))
                                NavigationDrawerItem(
                                    icon = { Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = "Logout", tint = Color.Red) },
                                    label = { Text(stringResource(R.string.logout), fontWeight = FontWeight.Bold, color = Color.Red) },
                                    selected = false,
                                    onClick = {
                                        scope.launch { drawerState.close() }
                                        sharedPref.edit().remove("logged_in_user").apply()
                                        backStack.clear()
                                        backStack.add(LoginRoute)
                                    }
                                )
                            }
                        }
                    },
                    gesturesEnabled = isLogged
                ) {
                    Scaffold(modifier = Modifier.fillMaxSize()) { padding ->
                        NavDisplay(
                            backStack = backStack,
                            onBack = { backStack.removeLastOrNull() },
                            entryProvider = entryProvider {
                                entry<LoginRoute> {
                                    LoginScreen(
                                        onLoginAttempt = { emailOrName, pass ->
                                            authenticateUser(this@MainActivity, emailOrName, pass)
                                        },
                                        onLoginSuccess = { email ->
                                            sharedPref.edit().putString("logged_in_user", email).apply()
                                            backStack.clear()
                                            val bVal = sharedPref.getString("budget_value", null)
                                            if (bVal != null) {
                                                backStack.add(HomeRouting(bVal))
                                            } else {
                                                backStack.add(InsertBudegetRoute)
                                            }
                                        },
                                        onNavigateToRegister = {
                                            backStack.add(RegisterRoute)
                                        }
                                    )
                                }

                                entry<RegisterRoute> {
                                    RegisterScreen(
                                        onRegisterAttempt = { name, email, pass ->
                                            registerUser(this@MainActivity, name, email, pass)
                                        },
                                        onRegisterSuccess = {
                                            backStack.clear()
                                            backStack.add(LoginRoute)
                                        },
                                        onNavigateBack = {
                                            backStack.removeLastOrNull()
                                        }
                                    )
                                }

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
                                        onOpenDrawer = {
                                            scope.launch { drawerState.open() }
                                        },
                                        onResetBudget = {
                                            sharedPref.edit().remove("budget_value").apply()
                                            expenses.clear()
                                            saveExpenses(this@MainActivity, emptyList())
                                            backStack.clear()
                                            backStack.add(InsertBudegetRoute)
                                        }
                                    )
                                }
                                entry<InsertExpenseRoute> {
                                    val currentBudget = sharedPref.getString("budget_value", null)?.toDoubleOrNull() ?: 0.0
                                    InsertExpenseScreen(
                                        budget = currentBudget,
                                        expenses = expenses,
                                        onAddExpense = { expense ->
                                            expenses.add(expense)
                                            saveExpenses(this@MainActivity, expenses)
                                            backStack.removeLastOrNull()
                                        },
                                        onNavigateBack = {
                                            backStack.removeLastOrNull()
                                        }
                                    )
                                }
                                entry<ExpensesListRoute> {
                                    ExpensesListScreen(
                                        expenses = expenses,
                                        onDeleteExpense = { exp ->
                                            expenses.remove(exp)
                                            saveExpenses(this@MainActivity, expenses)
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

    private fun registerUser(context: Context, name: String, email: String, pass: String): String? {
        val prefsReal = context.getSharedPreferences("SmartBudgetPrefs", MODE_PRIVATE)
        val jsonStr = prefsReal.getString("registered_users", null)
        val jsonArray = if (jsonStr != null) JSONArray(jsonStr) else JSONArray()

        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            if (obj.getString("email").equals(email, ignoreCase = true)) {
                return "Un compte existe déjà avec cet email."
            }
        }

        val newUser = JSONObject().apply {
            put("name", name)
            put("email", email)
            put("pass", pass)
        }
        jsonArray.put(newUser)
        prefsReal.edit().putString("registered_users", jsonArray.toString()).apply()
        return null // success
    }

    private fun authenticateUser(context: Context, emailOrName: String, pass: String): String? {
        val prefs = context.getSharedPreferences("SmartBudgetPrefs", MODE_PRIVATE)
        val jsonStr = prefs.getString("registered_users", null) ?: return null
        try {
            val jsonArray = JSONArray(jsonStr)
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                val email = obj.getString("email")
                val name = obj.getString("name")
                val storedPass = obj.getString("pass")
                if ((email.equals(emailOrName, ignoreCase = true) || name.equals(emailOrName, ignoreCase = true)) && storedPass == pass) {
                    return email
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return null
    }

    private fun getUserFullName(context: Context, email: String?): String {
        if (email == null) return "Utilisateur"
        val prefs = context.getSharedPreferences("SmartBudgetPrefs", MODE_PRIVATE)
        val jsonStr = prefs.getString("registered_users", null) ?: return email
        try {
            val jsonArray = JSONArray(jsonStr)
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                if (obj.getString("email").equals(email, ignoreCase = true)) {
                    return obj.getString("name")
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return email
    }

    private fun saveExpenses(context: Context, expenses: List<ExpenseEntity>) {
        val prefs = context.getSharedPreferences("SmartBudgetPrefs", MODE_PRIVATE)
        val jsonArray = JSONArray()
        for (exp in expenses) {
            val obj = JSONObject().apply {
                put("id", exp.id)
                put("title", exp.title)
                put("amount", exp.amount)
                put("category", exp.category)
                put("date", exp.date)
                put("budgetId", exp.budgetId)
            }
            jsonArray.put(obj)
        }
        prefs.edit().putString("expenses_json", jsonArray.toString()).apply()
    }

    private fun loadExpenses(context: Context): List<ExpenseEntity> {
        val prefs = context.getSharedPreferences("SmartBudgetPrefs", MODE_PRIVATE)
        val jsonStr = prefs.getString("expenses_json", null) ?: return emptyList()
        val list = mutableListOf<ExpenseEntity>()
        try {
            val jsonArray = JSONArray(jsonStr)
            fromIndex(jsonArray, list)
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return list
    }

    private fun fromIndex(jsonArray: JSONArray, list: MutableList<ExpenseEntity>){
        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            list.add(
                ExpenseEntity(
                    id = obj.getInt("id"),
                    title = obj.getString("title"),
                    amount = obj.getDouble("amount"),
                    category = obj.getString("category"),
                    date = obj.getLong("date"),
                    budgetId = obj.getInt("budgetId")
                )
            )
        }
    }
}
