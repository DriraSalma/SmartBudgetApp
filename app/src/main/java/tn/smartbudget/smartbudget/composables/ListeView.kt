package tn.smartbudget.smartbudget.composables

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import tn.smartbudget.smartbudget.R
import tn.smartbudget.smartbudget.entity.ExpenseEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ListeView(
    expenses: List<ExpenseEntity>,
    modifier: Modifier = Modifier,
    onDeleteExpense: ((ExpenseEntity) -> Unit)? = null
) {
    val dateFormatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    val generalCategory = stringResource(R.string.other_general)

    LazyColumn(modifier = modifier) {
        items(expenses) { exp ->
            val formattedDate = dateFormatter.format(Date(exp.date))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp, horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = exp.title,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF27548A),
                        fontSize = 16.sp
                    )
                    Text(
                        text = "${exp.category.ifBlank { generalCategory }} • $formattedDate",
                        color = Color.Gray,
                        fontSize = 12.sp
                    )
                }
                Text(
                    text = "${exp.amount} DT",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFF97A00),
                    fontSize = 16.sp,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
                if (onDeleteExpense != null) {
                    IconButton(onClick = { onDeleteExpense(exp) }) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Supprimer",
                            tint = Color.Red
                        )
                    }
                }
            }
        }
    }
}
