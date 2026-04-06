package com.example.mid_term1.data

import androidx.annotation.Keep

@Keep
data class Product(
    val id: String = "",
    val name: String = "",
    val type: String = "",
    val price: Long = 0,
    val fileUrl: String = ""
)

data class ProductUiState(
    val products: List<Product> = emptyList(),
    val isAdmin: Boolean = false,
    val userEmail: String? = null
)