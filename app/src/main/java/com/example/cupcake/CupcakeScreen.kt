
package com.example.cupcake

import androidx.compose.runtime.Composable
import com.example.cupcake.ui.*

@Composable
fun CupcakeApp(viewModel: OrderViewModel) {

    val uiState = viewModel.uiState.value

    StartOrderScreen(
        quantityOptions = listOf(1, 6, 12),
        onNextButtonClicked = {
            viewModel.setQuantity(it)
        }
    )
}