package com.example.multilevelcategory.data.model

data class NodeDto(
    val id: Long,
    val name: String,
    val price: Double? = null,
    val subcategories: List<NodeDto>? = null,
    val items: List<NodeDto>? = null,
    val isSuperCategory: Int? = null,
    val isCategory: Int? = null
) {
    val children: List<NodeDto>
        get() = (subcategories ?: emptyList()) + (items ?: emptyList())
}