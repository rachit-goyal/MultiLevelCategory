package com.example.multilevelcategory.domain.model

data class Node(
    val id: Long,
    val name: String,
    val price: Double? = null,
    val children: List<Node> = emptyList()
)