package com.example.robomind.ui

import android.widget.TextView
import com.example.robomind.state.RoboState

class RoboRenderer(
    private val stateText: TextView
) {

    fun render(state: RoboState) {
        val text = when (state) {
            RoboState.Idle -> "😐 Idle"
            RoboState.Curious -> "🤔 Curious"
            RoboState.Happy -> "😄 Happy"
            RoboState.Sleep -> "😴 Sleepy"
            RoboState.Angry -> "😡 Angry"
        }

        stateText.text = text
    }
}
