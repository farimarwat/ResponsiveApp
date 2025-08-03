package com.farimarwat.adaptivetutorial.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.farimarwat.adaptivetutorial.R
import com.farimarwat.adaptivetutorial.components.ProductItem
import com.farimarwat.adaptivetutorial.components.UserHeader
import com.farimarwat.adaptivetutorial.model.Product
import com.farimarwat.adaptivetutorial.model.User
import java.util.UUID

@Composable
fun ExpandedUI(products: List<Product>, user: User, onProductClick: (Product) -> Unit={}) {

    Row (
        modifier = Modifier.fillMaxSize()
    ){
        Column(
            modifier = Modifier
                .width(280.dp)
                .fillMaxHeight()
                .background(MaterialTheme.colorScheme.surface)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            UserHeader(
                user = user,
                expansionProgress = 1f
            )
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(products, key = { it.id }) { product ->
                ProductItem(
                    product = product,
                    modifier = Modifier.fillMaxWidth()
                ){
                    onProductClick(it)
                }
            }
        }
    }

}
