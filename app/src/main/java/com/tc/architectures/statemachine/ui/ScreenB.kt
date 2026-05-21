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
fun ScreenB(modifier : Modifier = Modifier,
            goto : (ScreenIntent) -> Unit
            ){

    Column(modifier.fillMaxSize()) {

        Text("Screen B", fontSize = 32.sp)

        Button({
            goto(ScreenIntent.GotoA)
        }) {
            Text("Goto A")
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