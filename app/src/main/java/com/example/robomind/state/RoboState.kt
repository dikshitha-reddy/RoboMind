package com.example.robomind.state

sealed class RoboState {
    object Idle : RoboState()
    object Curious : RoboState()
    object Happy : RoboState()
    object Angry : RoboState()
    object Sleep : RoboState()

    override fun toString(): String {
        return this::class.simpleName ?: "Unknown"
    }
}
