package com.farimarwat.adaptivetutorial

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.farimarwat.adaptivetutorial.data.ProductDataSource
import com.farimarwat.adaptivetutorial.model.Product
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainActivityViewModel: ViewModel() {
    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products = _products.asStateFlow()

    var _selectedProduct = MutableStateFlow<Product?>(null)
    val selectedProduct = _selectedProduct.asStateFlow()

    fun initialize() = viewModelScope.launch(Dispatchers.IO){
        _products.value = ProductDataSource.generate()
    }

    fun selectProduct(id:Int){
        _selectedProduct.value = _products.value.find { it.id == id }
    }
}