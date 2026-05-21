package com.tc.architectures.statemachine

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tc.architectures.statemachine.stateProcessor.ScreenIntent
import com.tc.architectures.statemachine.stateProcessor.ScreenState
import com.tc.architectures.statemachine.stateProcessor.process
import com.tc.architectures.statemachine.ui.ScreenA
import com.tc.architectures.statemachine.ui.ScreenB
import com.tc.architectures.statemachine.ui.ScreenC
import com.tc.architectures.statemachine.ui.ScreenD

@Composable
fun StateMachine(modifier: Modifier = Modifier, vm : StateMacViewmodel) {
    val whichScreen by vm.whichScreen.collectAsStateWithLifecycle()
    BackHandler() {
        vm.reduce(ScreenIntent.Back)
    }// takes care of back press

    Box(modifier.fillMaxSize()) {
        when (whichScreen.last()) {
            ScreenState.A -> {
                ScreenA { to ->
                   vm.reduce(to)
                }
            }

            ScreenState.B -> {
                ScreenB { to ->
                    vm.reduce(to)
                }
            }

            ScreenState.C -> {
                ScreenC { to ->
                    vm.reduce(to)
                }
            }

            ScreenState.D -> {
                ScreenD { to ->
                    vm.reduce(to)
                }
            }
        }
    }


}


