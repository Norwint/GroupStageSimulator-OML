package com.example.groupstagesimulator.model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.groupstagesimulator.simulation.GroupStageSimulator
import com.example.groupstagesimulator.simulation.SimpleStrengthSimulation

class GroupViewModelFactory : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(GroupViewModel::class.java)) {
            val simulationStrategy = SimpleStrengthSimulation()
            val simulator = GroupStageSimulator(simulationStrategy)
            return GroupViewModel(simulator) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}