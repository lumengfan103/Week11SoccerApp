package com.example.soccerapp.model

data class Team(
    override val name: String,
    val country: String,
    val league: String,
    val stadium: String,
    val foundedYear: Int
) : SoccerEntity