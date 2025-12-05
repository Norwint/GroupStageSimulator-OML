package com.example.groupstagesimulator.simulation

import com.example.groupstagesimulator.data.Match

interface MatchSimulationStrategy {
    fun simulate(match: Match)
}