package com.tc.architectures.statemachine

import androidx.lifecycle.ViewModel
import com.tc.architectures.statemachine.stateProcessor.ScreenIntent
import com.tc.architectures.statemachine.stateProcessor.ScreenState
import com.tc.architectures.statemachine.stateProcessor.process
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.Stack

class StateMacViewmodel : ViewModel() {


    private val _whichScreen = MutableStateFlow<List<ScreenState>>(listOf(ScreenState.A))
    val whichScreen = _whichScreen.asStateFlow()



    fun reduce(intent : ScreenIntent) {

        when(intent){
            ScreenIntent.Back -> {
                if(_whichScreen.value.size > 1){
                    _whichScreen.update {
                        it - it.last()
                    }
                }

           }
            else -> {
                _whichScreen.update {  it + process(intent, whichScreen.value.last()) }
            }
        }

    }
}