package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.Face
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.bottomNavigation.BottomNavigationItem
import com.example.myapplication.bottomNavigation.BottomNavigationItem.CHAT
import com.example.myapplication.bottomNavigation.BottomNavigationItem.HOME
import com.example.myapplication.bottomNavigation.BottomNavigationItem.SETTINGS
import com.example.myapplication.sampleScreen.SampleScreen
import com.example.myapplication.ui.theme.AlcubierrerootTheme
import com.github.octaone.alcubierre.LocalNavDrive
import com.github.octaone.alcubierre.action.back
import com.github.octaone.alcubierre.action.selectStack
import com.github.octaone.alcubierre.owner.AlcubierreNavDriveOwner
import com.github.octaone.alcubierre.reduce.BatchRootNavReducer
import com.github.octaone.alcubierre.reduce.DialogRootNavReducer
import com.github.octaone.alcubierre.reduce.ScreenRootNavReducer
import com.github.octaone.alcubierre.reduce.builder.reducerLinkedListOf
import com.github.octaone.alcubierre.render.AlcubierreAnimatedRender
import com.github.octaone.alcubierre.render.NavDriveOwnerSaver
import com.github.octaone.alcubierre.screen.ComposeDialog
import com.github.octaone.alcubierre.screen.ComposeScreen
import com.github.octaone.alcubierre.state.rootState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AlcubierrerootTheme {
                val navDriveOwner = remember {
                    AlcubierreNavDriveOwner<ComposeScreen, ComposeDialog>().also { owner ->
                        owner.initialize(
                            reducer = reducerLinkedListOf(
                                BatchRootNavReducer(),
                                DialogRootNavReducer(),
                                ScreenRootNavReducer()
                            ),
                            initialState = rootState {
                                stack(HOME.id) {
                                    screen(SampleScreen(HOME.id, HOME.title))
                                }
                                stack(CHAT.id) {
                                    screen(SampleScreen(CHAT.id, CHAT.title))
                                }
                                stack(SETTINGS.id) {
                                    screen(SampleScreen(SETTINGS.id, SETTINGS.title))
                                }
                            }
                        )
                    }
                }

                Scaffold(
                    bottomBar = {
                        val currentStackId by produceState(-1) {
                            navDriveOwner.stateFlow.collect { state ->
                                value = if (state.stackStates.size > 1) state.currentStackId else -1
                            }
                        }
                        if (currentStackId != -1) {
                            BottomAppBar {
                                BottomNavigationItem.entries.forEach { tab ->
                                    key(tab.id) {
                                        val isSelected = currentStackId == tab.id
                                        NavigationBarItem(
                                            icon = {
                                                Icon(if (isSelected) tab.selectedIcon else tab.unselectedIcon, null)
                                            },
                                            label = {
                                                Text(text = tab.title)
                                            },
                                            selected = isSelected,
                                            onClick = { navDriveOwner.selectStack(tab.id) },
                                        )
                                    }
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        CompositionLocalProvider(
                            LocalNavDrive provides navDriveOwner
                        ) {
                            NavDriveOwnerSaver(navDriveOwner)
                            BackHandler { navDriveOwner.back() }
                            AlcubierreAnimatedRender(
                                navDriveOwner = navDriveOwner,
                                addTransition = {
                                    slideInVertically { height -> height } + fadeIn() togetherWith
                                            slideOutVertically { height -> -height } + fadeOut()
                                },
                                removeTransition = {
                                    slideInVertically { height -> -height } + fadeIn() togetherWith
                                            slideOutVertically { height -> height } + fadeOut()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}