package com.example.myapplication.sampleScreen

import android.os.Bundle
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.core.os.bundleOf
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.ui.genericScreen.GenericScreen
import com.github.octaone.alcubierre.LocalNavDrive
import com.github.octaone.alcubierre.action.forward
import com.github.octaone.alcubierre.deeplink.processor.api.Deeplink
import com.github.octaone.alcubierre.screen.ComposeScreen
import com.github.octaone.alcubierre.state.ComposeRootNavState
import kotlinx.parcelize.Parcelize

@Parcelize
//@Deeplink("myapp://sample?id={id}")
class SampleScreen(
    val someId: Int,
    val stackName: String,
) : ComposeScreen() {

    override fun getSavedStateDefaultArguments(): Bundle =
        bundleOf("SOME_ID" to someId, "STACK_NAME" to stackName)

    @Composable
    override fun Content() {

        val viewModel: SampleViewModel = viewModel {
            SampleViewModel(someId, stackName)
        }
        val navDrive = LocalNavDrive.current
        val state by viewModel.state.collectAsState()

        GenericScreen(text = state.title) {
            navDrive.forward(SampleScreen(someId + 1, stackName))
        }
    }
}
