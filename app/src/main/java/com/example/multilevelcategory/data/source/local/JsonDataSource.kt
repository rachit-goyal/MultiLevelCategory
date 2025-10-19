package com.example.multilevelcategory.data.source.local

import android.content.Context
import com.example.multilevelcategory.data.model.MenuDto
import com.google.gson.Gson
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class JsonDataSource @Inject constructor(
    @param:ApplicationContext private val context: Context
) {
    private val gson = Gson()

    fun loadMenu(): MenuDto {
        val json = context.assets.open("menu.json").bufferedReader().use { it.readText() }
        return gson.fromJson(json, MenuDto::class.java)
    }
}