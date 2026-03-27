package com.example.soccerapp.model

data class Player(
    override val name: String,
    val age: Int,
    val nationality: String,
    val position: String,
    val club: String,
    val number: Int
) : SoccerEntity