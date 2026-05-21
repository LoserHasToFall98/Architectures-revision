package com.tc.architectures.statemachine.stateProcessor

sealed interface ScreenState{
    data object A : ScreenState
    data object B : ScreenState
    data object C : ScreenState
    data object D : ScreenState
}

sealed interface ScreenIntent {
    data object GotoA : ScreenIntent
    data object GotoB : ScreenIntent
    data object GotoC : ScreenIntent
    data object GotoD : ScreenIntent

    data object Back : ScreenIntent
}



