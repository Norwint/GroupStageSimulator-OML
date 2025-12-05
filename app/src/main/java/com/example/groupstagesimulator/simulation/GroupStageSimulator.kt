package com.example.groupstagesimulator.simulation

import com.example.groupstagesimulator.data.Match
import com.example.groupstagesimulator.data.Team
import com.example.groupstagesimulator.data.TeamStats

class GroupStageSimulator(private val simulationStrategy: MatchSimulationStrategy) {

    fun generateMatches(teams: List<Team>): List<Match> {

        if (teams.size != 4) {
            return emptyList()
        }

        return listOf(
            /** Round 1 */
            Match(teams[0], teams[3]),
            Match(teams[2], teams[1]),

            /** Round 2 */
            Match(teams[1], teams[0]),
            Match(teams[3], teams[2]),

            /** Round 3 */
            Match(teams[3], teams[1]),
            Match(teams[2], teams[0])
        )
    }

    fun simulateMatch(match: Match) {
        simulationStrategy.simulate(match)
    }

    fun calculateTable(teams: List<Team>, matches: List<Match>): List<TeamStats> {

        val statsMap = teams.associate { it.name to TeamStats(it) }

        matches.forEach { match ->

            if (match.homeScore != null && match.awayScore != null) {
                val homeStats = statsMap[match.homeTeam.name]!!
                val awayStats = statsMap[match.awayTeam.name]!!

                homeStats.played++
                awayStats.played++

                homeStats.goalsFor += match.homeScore!!
                awayStats.goalsFor += match.awayScore!!
                homeStats.goalsAgainst += match.awayScore!!
                awayStats.goalsAgainst += match.homeScore!!

                when {
                    match.homeScore!! > match.awayScore!! -> {
                        homeStats.wins++
                        awayStats.losses++
                    }
                    match.homeScore!! < match.awayScore!! -> {
                        awayStats.wins++
                        homeStats.losses++
                    }
                    else -> {
                        homeStats.draws++
                        awayStats.draws++
                    }
                }
            }
        }

        return sortTable(statsMap.values.toList(), matches)
    }

    private fun sortTable(stats: List<TeamStats>, matches: List<Match>): List<TeamStats> {
        return stats.sortedWith(
            compareByDescending<TeamStats> { it.points }
                .thenByDescending { it.goalDifference }
                .thenByDescending { it.goalsFor }
                .thenBy { it.goalsAgainst }
                .thenByDescending { team1 ->
                    val team2 = stats.firstOrNull { it != team1 } ?: return@thenByDescending 0
                    headToHeadResult(team1, team2, matches)
                }
        )
    }

    private fun headToHeadResult(team1: TeamStats, team2: TeamStats, matches: List<Match>): Int {
        val match = matches.firstOrNull {
            (it.homeTeam.name == team1.team.name && it.awayTeam.name == team2.team.name) ||
                    (it.homeTeam.name == team2.team.name && it.awayTeam.name == team1.team.name)
        } ?: return 0

        return when {
            match.homeTeam.name == team1.team.name -> match.homeScore!!.compareTo(match.awayScore!!)
            else -> match.awayScore!!.compareTo(match.homeScore!!)
        }
    }
}