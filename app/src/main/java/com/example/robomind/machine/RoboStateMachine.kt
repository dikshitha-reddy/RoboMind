package com.example.robomind.machine

import com.example.robomind.input.RoboInput
import com.example.robomind.state.RoboState

class RoboStateMachine(
    private val onStateChanged: (RoboState) -> Unit
) {

    private var lastFaceSeenTime = System.currentTimeMillis()
    private var angryUntil = 0L
    private var current: RoboState = RoboState.Idle

    fun update(input: RoboInput) {
        val now = System.currentTimeMillis()

        // 🔴 ANGRY HAS HIGHEST PRIORITY
        if (input.loudSound) {
            current = RoboState.Angry
            angryUntil = now + 3000 // angry for 3 seconds
            onStateChanged(current)
            return
        }

        // Stay angry for duration
        if (current == RoboState.Angry && now < angryUntil) {
            onStateChanged(current)
            return
        }

        // NORMAL FSM (already working)
        if (input.faceDetected) {
            lastFaceSeenTime = now
            current = when (current) {
                RoboState.Idle -> RoboState.Curious
                RoboState.Curious -> RoboState.Happy
                RoboState.Sleep -> RoboState.Curious
                else -> RoboState.Happy
            }
        } else {
            val noFaceDuration = now - lastFaceSeenTime
            current = if (noFaceDuration > 10_000) {
                RoboState.Sleep
            } else {
                RoboState.Idle
            }
        }

        onStateChanged(current)
    }
}
