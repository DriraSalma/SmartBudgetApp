package tn.smartbudget.smartbudget.composables

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun ButtonFloating(onClick: () -> Unit, modifier: Modifier = Modifier) {
    FloatingActionButton(
        modifier = modifier,
        onClick = { onClick() },
        contentColor = Color.White,
        containerColor = Color(0xFF78C841)
    ) {
        Icon(Icons.Filled.Add, "Floating action button.")
    }
}
