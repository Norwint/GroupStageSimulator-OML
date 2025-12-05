package com.example.groupstagesimulator.data

data class GroupUiState(
    val teams: List<Team> = emptyList(),
    val matches: List<Match> = emptyList(),
    val table: List<TeamStats> = emptyList(),
    val isLoading: Boolean = true
)