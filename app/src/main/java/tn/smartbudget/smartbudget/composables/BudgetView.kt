package tn.smartbudget.smartbudget.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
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

@Composable
fun BudgetView (budget: String, modifier: Modifier = Modifier){
    Column (
    modifier = modifier
        .padding(10.dp),
    verticalArrangement = Arrangement.Center,
    horizontalAlignment = Alignment.CenterHorizontally
        
    ) {
        Row() {
            Text(
                text = stringResource(R.string.budget_label),
                color = Color.White,
                fontSize = 20.sp,
                modifier = Modifier.padding(5.dp)
            )

        }
        Row() {
            Text(
                text = budget +"DT",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 45.sp,
                modifier = Modifier.padding(5.dp)
            )


        }
    }

}
