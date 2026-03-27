package com.example.soccerapp.data

import com.example.soccerapp.model.Team
import com.example.soccerapp.model.Player
import com.example.soccerapp.model.Match

object DataProvider {

    fun getTeams(): List<Team> {
        return listOf(
            Team("FC Barcelona", "Spain", "La Liga", "Camp Nou", 1899),
            Team("Manchester United", "England", "Premier League", "Old Trafford", 1878),
            Team("Bayern Munich", "Germany", "Bundesliga", "Allianz Arena", 1900),
            Team("Juventus", "Italy", "Serie A", "Allianz Stadium", 1897),
            Team("Paris Saint-Germain", "France", "Ligue 1", "Parc des Princes", 1970),
            Team("Ajax Amsterdam", "Netherlands", "Eredivisie", "Johan Cruyff Arena", 1900),
            Team("River Plate", "Argentina", "Primera División", "El Monumental", 1901),
            Team("Flamengo", "Brazil", "Brasileirão", "Maracanã", 1895)
        )
    }

    fun getPlayers(): List<Player> {
        return listOf(
            Player("Messi", 34, "Argentina", "Forward", "Inter Miami", 10),
            Player("Ronaldo", 36, "Portugal", "Forward", "Al Nassr", 7),
            Player("Mbappe", 24, "France", "Forward", "PSG", 7),
            Player("De Bruyne", 32, "Belgium", "Midfielder", "Man City", 17),
            Player("Van Dijk", 31, "Netherlands", "Defender", "Liverpool", 4)
        )
    }

    fun getMatches(): List<Match> {
        return listOf(
            Match("Barcelona", "Real Madrid", "2-1", "La Liga", "2023-04-10", "Camp Nou"),
            Match("Bayern", "Dortmund", "4-2", "Bundesliga", "2023-04-01", "Allianz Arena")
        )
    }
}