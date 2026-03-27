package com.example.soccerapp.iterator

import com.example.soccerapp.model.Team

class TeamIterator(private val teams: List<Team>) : Iterator<Team> {

    private var index = 0

    override fun hasNext(): Boolean {
        return index < teams.size
    }

    override fun next(): Team {
        return teams[index++]
    }
}