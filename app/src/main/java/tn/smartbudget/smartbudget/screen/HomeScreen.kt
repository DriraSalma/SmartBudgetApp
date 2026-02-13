package tn.smartbudget.smartbudget.screen

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavKey
import tn.smartbudget.smartbudget.composables.*
import tn.smartbudget.smartbudget.entity.ExpenseEntity
import java.time.LocalDate
import java.time.format.DateTimeFormatter

data class HomeRouting(
    val budget: String
) : NavKey

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomeScreen(budget: String, expenses: List<ExpenseEntity>, onClick: () -> Unit) {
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
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Smart Budget",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF27548A),
                modifier = Modifier.padding(10.dp)
            )
            
            Text(
                text = currentDate,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF27548A)
            )

            BudgetView(
                budget = budget,
                modifier = Modifier
                    .padding(20.dp)
                    .background(
                        color = Color(0xFF78C841),
                        shape = RoundedCornerShape(8.dp)
                    )
                    .height(140.dp)
                    .fillMaxWidth()
            )

            OverviewView(
                budget = budgetDouble,
                expenses = expenses,
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .background(
                        color = Color(0xFFF97A00),
                        shape = RoundedCornerShape(8.dp)
                    )
                    .fillMaxWidth()
            )

            RegleView(
                budgetDouble,
                modifier = Modifier
                    .padding(10.dp)
                    .height(120.dp)
                    .fillMaxWidth()
            )

            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(top = 5.dp, start = 16.dp, end = 16.dp, bottom = 16.dp)
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .weight(1f) // Use weight to fill available space and allow scrolling in ListeView
            ) {
                Text(
                    "Expenses",
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF27548A),
                    modifier = Modifier
                        .padding(10.dp)
                        .align(Alignment.CenterHorizontally)
                )
                
                ListeView(
                    expenses = expenses,
                    modifier = Modifier
                        .fillMaxWidth()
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
