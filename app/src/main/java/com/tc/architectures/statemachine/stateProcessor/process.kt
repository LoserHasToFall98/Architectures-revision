package com.tc.architectures.statemachine.stateProcessor

fun process(intent : ScreenIntent, currentState : ScreenState) : ScreenState{
    return when(currentState){
        ScreenState.A -> {
            when(intent){
                ScreenIntent.GotoA -> {
                    currentState
                }
                ScreenIntent.GotoB -> {
                    ScreenState.B
                }
                ScreenIntent.GotoC -> {
                    ScreenState.C
                }
                ScreenIntent.GotoD -> {
                    ScreenState.D
                }

                else -> { currentState}
            }
        }
        ScreenState.B -> {
            when(intent){
                ScreenIntent.GotoA -> {
                    ScreenState.A
                }
                ScreenIntent.GotoB -> {
                    currentState
                }
                ScreenIntent.GotoC -> {
                    ScreenState.C
                }
                ScreenIntent.GotoD -> {
                    ScreenState.D
                }
                else -> { currentState}
            }
        }
        ScreenState.C -> {
            when(intent){
                ScreenIntent.GotoA -> {
                    ScreenState.A
                }
                ScreenIntent.GotoB -> {
                    ScreenState.B
                }
                ScreenIntent.GotoC -> {
                    currentState
                }
                ScreenIntent.GotoD -> {
                    ScreenState.D
                }
                else -> { currentState}
            }
        }
        ScreenState.D -> {
            when(intent){
                ScreenIntent.GotoA -> {
                    ScreenState.A
                }
                ScreenIntent.GotoB -> {
                    ScreenState.B
                }
                ScreenIntent.GotoC -> {
                    ScreenState.C
                }
                ScreenIntent.GotoD -> {
                    currentState
                }
                else -> { currentState}
            }
        }
    }
}    