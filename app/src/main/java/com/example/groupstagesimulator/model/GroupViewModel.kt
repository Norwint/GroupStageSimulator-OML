package com.example.groupstagesimulator.model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.groupstagesimulator.simulation.GroupStageSimulator
import com.example.groupstagesimulator.data.GroupUiState
import com.example.groupstagesimulator.data.Team
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GroupViewModel(private val simulator: GroupStageSimulator) : ViewModel() {

    private val _uiState = MutableStateFlow(GroupUiState())
    val uiState: StateFlow<GroupUiState> = _uiState.asStateFlow()

    private val teams = listOf(
        Team("Madrid", 8),
        Team("Napoli", 6),
        Team("Munich", 7),
        Team("Monaco", 5)
    )

    init {
        runSimulation()
    }

    fun runSimulation() {
        viewModelScope.launch {

            _uiState.update { it.copy(isLoading = true) }

            val matches = simulator.generateMatches(teams)

            matches.forEach { match ->
                simulator.simulateMatch(match)
            }

            val table = simulator.calculateTable(teams, matches)

            _uiState.update { currentState ->
                currentState.copy(
                    matches = matches,
                    table = table,
                    isLoading = false
                )
            }
        }
    }
}