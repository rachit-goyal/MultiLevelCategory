package com.example.multilevelcategory.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.multilevelcategory.domain.model.Node
import com.example.multilevelcategory.domain.useCase.GetMenuUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MenuViewModel @Inject constructor(
    private val getMenuUseCase: GetMenuUseCase
) : ViewModel() {

    private val _currentList = MutableStateFlow<List<Node>>(emptyList())
    val currentList = _currentList.asStateFlow()

    private val _breadcrumb = MutableStateFlow(listOf("Home"))
    val breadcrumb = _breadcrumb.asStateFlow()

    private val stack = mutableListOf<Node>()
    private var rootNodes: List<Node> = emptyList()

    init {
        viewModelScope.launch {
            rootNodes = getMenuUseCase()
            _currentList.value = rootNodes
        }
    }

    fun onNodeClicked(node: Node) {
        if (node.children.isNotEmpty()) {
            stack.add(node)
            _currentList.value = node.children
            _breadcrumb.value = listOf("Home") + stack.map { it.name }
        }
    }

    fun onBreadcrumbClicked(index: Int) {
        if (index == 0) {
            stack.clear()
            _currentList.value = rootNodes
            _breadcrumb.value = listOf("Home")
        } else {
            stack.subList(index, stack.size).clear()
            _currentList.value = stack.lastOrNull()?.children ?: rootNodes
            _breadcrumb.value = listOf("Home") + stack.map { it.name }
        }
    }
}