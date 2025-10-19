package com.example.multilevelcategory.data.repository

import com.example.multilevelcategory.data.NodeMapper.toDomain
import com.example.multilevelcategory.data.source.local.JsonDataSource
import com.example.multilevelcategory.domain.model.Node
import com.example.multilevelcategory.domain.repository.MenuRepository
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MenuRepositoryImpl @Inject constructor(
    private val localDataSource: JsonDataSource
) : MenuRepository {

    override suspend fun getMenu(): List<Node> = withContext(Dispatchers.IO) {
        val dto = localDataSource.loadMenu()
        dto.categories.map { it.toDomain() }
    }
}