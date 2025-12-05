package com.example.groupstagesimulator.simulation
import com.example.groupstagesimulator.data.Match
import kotlin.random.Random

class SimpleStrengthSimulation : MatchSimulationStrategy {
    override fun simulate(match: Match) {
        val homeGoals = Random.nextInt(0, 4) + (match.homeTeam.strengths / 3)
        val awayGoals = Random.nextInt(0, 4) + (match.awayTeam.strengths / 3)

        match.homeScore = homeGoals
        match.awayScore = awayGoals
    }
}