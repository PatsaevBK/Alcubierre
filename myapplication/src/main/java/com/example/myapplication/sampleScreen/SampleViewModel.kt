package com.example.myapplication.sampleScreen

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow

class SampleViewModel(someId: Int, stackName: String,) : ViewModel() {

    val state = MutableStateFlow(SampleContract.State(someId, stackName))
}