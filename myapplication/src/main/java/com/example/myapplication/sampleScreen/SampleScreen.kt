package com.example.myapplication.sampleScreen

import android.os.Bundle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.core.os.bundleOf
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.ui.genericScreen.GenericScreen
import com.github.octaone.alcubierre.LocalNavDrive
import com.github.octaone.alcubierre.action.forward
import com.github.octaone.alcubierre.deeplink.processor.api.Deeplink
import com.github.octaone.alcubierre.deeplink.processor.api.DeeplinkParam
import com.github.octaone.alcubierre.screen.ComposeScreen
import kotlinx.parcelize.Parcelize

@Parcelize
@Deeplink("rpm://sample?id={id}&stackName={stackName}")
@Deeplink("rpm://sample/{id}/{stackName}")
data class SampleScreen(
    @DeeplinkParam(name = "id") val id: Int,
    @DeeplinkParam(name = "stackName") val stackName: String,
) : ComposeScreen() {

    override fun getSavedStateDefaultArguments(): Bundle =
        bundleOf("id" to id, "stackName" to stackName)

    @Composable
    override fun Content() {

        val viewModel: SampleViewModel = viewModel {
            SampleViewModel(id, stackName)
        }
        val navDrive = LocalNavDrive.current
        val state by viewModel.state.collectAsState()
        println("XXX arg id = $id, ")
        GenericScreen(text = state.title) {
            navDrive.forward(SampleScreen(id + 1, stackName))
        }
    }
}
