package com.example.multilevelcategory.domain.useCase

import com.example.multilevelcategory.domain.model.Node
import com.example.multilevelcategory.domain.repository.MenuRepository
import jakarta.inject.Inject

class GetMenuUseCase @Inject constructor(
    private val repository: MenuRepository
) {
    suspend operator fun invoke(): List<Node> = repository.getMenu()
}