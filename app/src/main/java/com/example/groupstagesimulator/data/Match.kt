package com.example.groupstagesimulator.data

data class Match(
    val homeTeam: Team,
    val awayTeam: Team,
    var homeScore: Int? = null,
    var awayScore: Int? = null
)