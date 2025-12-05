package com.example.groupstagesimulator

import com.example.groupstagesimulator.data.Match
import com.example.groupstagesimulator.data.Team
import com.example.groupstagesimulator.simulation.GroupStageSimulator
import com.example.groupstagesimulator.simulation.MatchSimulationStrategy
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class GroupStageSimulatorTest {

    private lateinit var simulator: GroupStageSimulator
    class ControlledSimulation : MatchSimulationStrategy {
        private val results = mutableListOf(
            2 to 1,
            0 to 0
        )
        override fun simulate(match: Match) {
            if (results.isNotEmpty()) {
                val result = results.removeAt(0)
                match.homeScore = result.first
                match.awayScore = result.second
            }
        }
    }

    @Before
    fun setUp() {
        simulator = GroupStageSimulator(ControlledSimulation())
    }

    @Test
    fun calculateTable_PointsCalculation_IsCorrect() {
        val teamA = Team("Team A", 10)
        val teamB = Team("Team B", 8)
        val teams = listOf(teamA, teamB)

        val match1 = Match(teamA, teamB)
        val match2 = Match(teamB, teamA)
        val matches = listOf(match1, match2)

        matches.forEach { simulator.simulateMatch(it) }

        val table = simulator.calculateTable(teams, matches)

        val statsA = table.first { it.team.name == "Team A" }
        val statsB = table.first { it.team.name == "Team B" }

        assertEquals(4, statsA.points)
        assertEquals(1, statsB.points)
        assertEquals(1, statsA.wins)
        assertEquals(1, statsB.draws)
    }
}