package com.example.multilevelcategory.domain.repository

import com.example.multilevelcategory.domain.model.Node

interface MenuRepository {
    suspend fun getMenu(): List<Node>
}