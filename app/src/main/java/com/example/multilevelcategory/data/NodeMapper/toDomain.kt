package com.example.multilevelcategory.data.NodeMapper

import com.example.multilevelcategory.domain.model.Node
import com.example.multilevelcategory.data.model.NodeDto

fun NodeDto.toDomain(): Node {
    return Node(
        id = id,
        name = name,
        price = price,
        children = children.map { it.toDomain() }
    )
}