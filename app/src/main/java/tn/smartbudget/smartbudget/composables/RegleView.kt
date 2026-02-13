package tn.smartbudget.smartbudget.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable

fun RegleView(salair: Double, modifier: Modifier = Modifier) {
    var essentiel = (salair * 0.5).toDouble()
    var loisir = (salair * 0.3).toDouble()
    var epargne = (salair * 0.2).toDouble()

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,


    ) {
        Box(
            modifier = Modifier
                .padding(4.dp)
                .background(color = Color.White, shape = RoundedCornerShape(8.dp))
                .width(120.dp)
                .padding(8.dp)
                .height(120.dp)
            ,

        ) {
            Column {
                Text(text = "50% Needs", color = Color(0xFF008BFF))
                Text(text = "$essentiel", color = Color(0xFF008BFF),fontWeight = FontWeight.Bold,fontSize = 30.sp)

            }
        }

        Box(
            modifier = Modifier
                .padding(4.dp)
                .background(color = Color.White, shape = RoundedCornerShape(8.dp))
                .width(120.dp)
                .padding(8.dp)
                .height(120.dp)

        ) {
            Column {
                Text(text = "30% Wants", color = Color(0xFF8F0177) )
                Text(text = "$loisir", color = Color(0xFF8F0177) ,
                        fontWeight = FontWeight.Bold,fontSize = 30.sp)
            }
        }

        Box(
            modifier = Modifier
                .padding(4.dp)
                .background(color = Color.White, shape = RoundedCornerShape(8.dp))
                .width(120.dp)
                .padding(8.dp)
                .height(120.dp)

        ) {
            Column {
                Text(text = "20% Savings", color = Color(0xFFFA5C5C))
                Text(text = "$epargne",  color = Color(0xFFFA5C5C),fontWeight = FontWeight.Bold, fontSize = 30.sp)
            }
        }
    }
}