package tn.smartbudget.smartbudget.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import tn.smartbudget.smartbudget.R
import tn.smartbudget.smartbudget.entity.ExpenseEntity

@Composable
fun OverviewView(budget: Double, expenses: List<ExpenseEntity>, modifier: Modifier = Modifier) {
    val expensesTotal = expenses.sumOf { it.amount }
    val remainingTotal = budget - expensesTotal

    Row(
        modifier = modifier
            .padding(10.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Column {
            Text(
                text = stringResource(R.string.expenses_label),
                color = Color.White,
                modifier = Modifier.padding(5.dp)
            )
            Text(
                text = "$expensesTotal DT",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
                modifier = Modifier.padding(5.dp)
            )
        }
        Column {
            Text(
                text = stringResource(R.string.remaining_label),
                color = Color.White,
                modifier = Modifier.padding(5.dp)
            )
            Text(
                text = "$remainingTotal DT",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
                modifier = Modifier.padding(5.dp)
            )
        }
    }
}
