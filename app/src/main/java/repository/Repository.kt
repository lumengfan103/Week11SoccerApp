package com.example.soccerapp.repository

import com.example.soccerapp.model.SoccerEntity

class Repository<T : SoccerEntity> {

    private val items = mutableListOf<T>()

    fun add(item: T) {
        items.add(item)
    }

    fun getAll(): List<T> {
        return items
    }

    fun filter(condition: (T) -> Boolean): List<T> {
        return items.filter(condition)
    }
}