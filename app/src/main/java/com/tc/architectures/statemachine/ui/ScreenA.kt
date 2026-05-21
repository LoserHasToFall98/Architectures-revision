package com.tc.architectures.statemachine.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import com.tc.architectures.statemachine.stateProcessor.ScreenIntent


@Composable
fun ScreenA(modifier : Modifier = Modifier,
            goto : (ScreenIntent) -> Unit
            ){

    Column(modifier.fillMaxSize()) {

        Text("Screen A", fontSize = 32.sp)

        Button({
            goto(ScreenIntent.GotoB)
        }) {
            Text("Goto B")
        }

        Button({
            goto(ScreenIntent.GotoC)
        }) {
            Text("Goto C")
        }

        Button({
            goto(ScreenIntent.GotoD)
        }) {
            Text("Goto D")
        }
    }


}