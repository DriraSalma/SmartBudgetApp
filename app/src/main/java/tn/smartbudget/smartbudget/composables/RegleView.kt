package tn.smartbudget.smartbudget.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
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
fun RegleView(salair: Double, expenses: List<ExpenseEntity>, modifier: Modifier = Modifier) {
    val essentielTotal = salair * 0.5
    val loisirTotal = salair * 0.3
    val epargneTotal = salair * 0.2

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

    val essentielRemaining = essentielTotal - essentielSpent
    val loisirRemaining = loisirTotal - loisirSpent
    val epargneRemaining = epargneTotal - epargneSpent

    val essentielProgress = if (essentielTotal > 0) (essentielSpent / essentielTotal).toFloat().coerceIn(0f, 1f) else 0f
    val loisirProgress = if (loisirTotal > 0) (loisirSpent / loisirTotal).toFloat().coerceIn(0f, 1f) else 0f
    val epargneProgress = if (epargneTotal > 0) (epargneSpent / epargneTotal).toFloat().coerceIn(0f, 1f) else 0f

    val ruleTitle = stringResource(R.string.rule_50_30_20)
    val restText = stringResource(R.string.rest_txt)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(color = Color.White, shape = RoundedCornerShape(8.dp))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = ruleTitle,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF27548A)
        )

        EnvelopeProgressRow("50% Needs (Besoins)", essentielSpent, essentielTotal, essentielRemaining, essentielProgress, Color(0xFF008BFF), restText)
        EnvelopeProgressRow("30% Wants (Loisirs)", loisirSpent, loisirTotal, loisirRemaining, loisirProgress, Color(0xFF8F0177), restText)
        EnvelopeProgressRow("20% Savings (Épargne)", epargneSpent, epargneTotal, epargneRemaining, epargneProgress, Color(0xFF78C841), restText)
    }
}

@Composable
fun EnvelopeProgressRow(title: String, spent: Double, total: Double, remaining: Double, progress: Float, color: Color, restText: String) {
    val percentage = (progress * 100).toInt()
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = title, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = color)
            Text(text = "$percentage% (${spent.toInt()} / ${total.toInt()} DT)", fontSize = 12.sp, color = Color.Gray)
        }
        Spacer(modifier = Modifier.height(4.dp))
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp),
            color = if (progress >= 1.0f) Color.Red else color,
            trackColor = color.copy(alpha = 0.2f),
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 2.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "$restText: ${remaining.toInt()} DT", fontSize = 11.sp, color = if (remaining < 0) Color.Red else Color.DarkGray)
        }
    }
}
