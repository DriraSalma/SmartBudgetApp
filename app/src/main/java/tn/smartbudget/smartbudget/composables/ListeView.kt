package tn.smartbudget.smartbudget.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import tn.smartbudget.smartbudget.entity.ExpenseEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
@Composable
fun ListeView(expenses: List<ExpenseEntity>, modifier: Modifier = Modifier) {
    val dateFormatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    LazyColumn(modifier = modifier) {

        items(expenses) { exp ->
            val formattedDate = dateFormatter.format(Date(exp.date))
            Row(
                modifier = modifier
                    .padding(5.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
                Column {
                    Text(
                        text = "${exp.title}  ",
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(10.dp)
                    )
                }
                Column {
                    Text(
                        text = "  $formattedDate  ",
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(10.dp)
                    )
                }
                Column {
                    Text(
                        text = "  ${exp.amount} DT ",
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }

        }
    }
}
