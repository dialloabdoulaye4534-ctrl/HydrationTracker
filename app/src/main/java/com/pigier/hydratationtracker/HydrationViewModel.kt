package com.pigier.hydratationtracker

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class HydrationState(
    val currentMl: Int = 0,
    val goalMl: Int = 2000
)

class HydrationViewModel : ViewModel() {

    private val _state = MutableStateFlow(HydrationState())
    val state: StateFlow<HydrationState> = _state

    fun addWater(amountMl: Int = 250) {
        val updated = _state.value.currentMl + amountMl
        _state.value = _state.value.copy(currentMl = updated.coerceAtMost(_state.value.goalMl * 2))
    }

    fun reset() {
        _state.value = _state.value.copy(currentMl = 0)
    }
}
