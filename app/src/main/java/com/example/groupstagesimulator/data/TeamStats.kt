package com.example.groupstagesimulator.data

data class TeamStats(
    val team: Team,
    var played: Int = 0,
    var wins: Int = 0,
    var draws: Int = 0,
    var losses: Int = 0,
    var goalsFor: Int = 0,
    var goalsAgainst: Int = 0
) {
    val goalDifference: Int
        get() = goalsFor - goalsAgainst

    val points: Int
        get() = (wins * 3) + draws
}