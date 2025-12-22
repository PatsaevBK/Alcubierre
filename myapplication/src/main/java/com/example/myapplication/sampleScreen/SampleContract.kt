package com.example.myapplication.sampleScreen

sealed interface SampleContract {
    data class State(val id: Int, val name: String): SampleContract {
        val title: String
            get() = buildString {
                append(id)
                append(" ")
                append(name)
            }
    }
}