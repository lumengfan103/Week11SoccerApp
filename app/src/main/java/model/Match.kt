package com.example.soccerapp.model

data class Match(
    val homeTeam: String,
    val awayTeam: String,
    val score: String,
    val league: String,
    val date: String,
    val stadium: String
) : SoccerEntity {

    override val name: String
        get() = "$homeTeam vs $awayTeam"
}