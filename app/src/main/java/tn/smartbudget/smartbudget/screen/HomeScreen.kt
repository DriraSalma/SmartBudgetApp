package tn.smartbudget.smartbudget.screen

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.IconButton
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavKey
import tn.smartbudget.smartbudget.R
import tn.smartbudget.smartbudget.composables.*
import tn.smartbudget.smartbudget.entity.ExpenseEntity
import java.time.LocalDate
import java.time.format.DateTimeFormatter

data class HomeRouting(
    val budget: String
) : NavKey

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomeScreen(
    budget: String,
    expenses: List<ExpenseEntity>,
    onClick: () -> Unit,
    onOpenDrawer: () -> Unit,
    onResetBudget: () -> Unit
) {
    // Use safeDrawingPadding to avoid overlapping with status bar and navigation bar
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xFFFAF9EE))
            .statusBarsPadding()
    ) {
        // Safe conversion to avoid crash if budget is not a valid number
        val budgetDouble = budget.toDoubleOrNull() ?: 0.0
        
        val currentDate = remember {
            LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onOpenDrawer) {
                    Icon(
                        imageVector = Icons.Default.Menu,
                        contentDescription = "Ouvrir le menu",
                        tint = Color(0xFF27548A)
                    )
                }
                Text(
                    text = stringResource(R.string.app_name),
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF27548A)
                )
                IconButton(onClick = onResetBudget) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Réinitialiser le budget",
                        tint = Color(0xFF27548A)
                    )
                }
            }
            
            Text(
                text = currentDate,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF27548A)
            )

            BudgetView(
                budget = budget,
                modifier = Modifier
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .background(
                        color = Color(0xFF78C841),
                        shape = RoundedCornerShape(8.dp)
                    )
                    .height(110.dp)
                    .fillMaxWidth()
            )

            OverviewView(
                budget = budgetDouble,
                expenses = expenses,
                modifier = Modifier
                    .padding(horizontal = 16.dp, vertical = 4.dp)
                    .background(
                        color = Color(0xFFF97A00),
                        shape = RoundedCornerShape(8.dp)
                    )
                    .fillMaxWidth()
            )

            RegleView(
                budgetDouble,
                expenses,
                modifier = Modifier
                    .padding(horizontal = 16.dp, vertical = 4.dp)
                    .fillMaxWidth()
            )

            // Fixed Section Title and Scrollable Expenses List
            Column(
                Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(8.dp)
                    )
            ) {
                Text(
                    text = stringResource(R.string.expenses),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF27548A),
                    modifier = Modifier
                        .padding(8.dp)
                        .align(Alignment.CenterHorizontally)
                )
                
                ListeView(
                    expenses = expenses,
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(horizontal = 8.dp)
                )
            }
        }

        ButtonFloating(
            onClick = onClick,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
                .navigationBarsPadding() // Avoid overlapping with navigation bar
        )
    }
}
