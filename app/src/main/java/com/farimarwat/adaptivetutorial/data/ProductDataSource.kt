package com.farimarwat.adaptivetutorial.data

import com.farimarwat.adaptivetutorial.model.Product
import com.farimarwat.adaptivetutorial.model.Rating


object ProductDataSource {

    private val categories = listOf("Electronics", "Books", "Clothing", "Home", "Toys")

    fun generate(): List<Product> {
        return List(50) { index ->
            Product(
                id = index + 1,
                title = "Product ${index + 1}",
                price = (10..100).random().toDouble(),
                description = "This is the description of product ${index + 1}.",
                category = categories.random(),
                image = "https://picsum.photos/id/${index+1}/200/300",
                rating = Rating(
                    rate = (10..50).random() / 10.0,
                    count = (10..500).random()
                )
            )
        }
    }
}