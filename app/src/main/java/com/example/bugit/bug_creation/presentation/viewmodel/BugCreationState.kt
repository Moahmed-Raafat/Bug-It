package com.example.bugit.bug_creation.presentation.viewmodel

data class BugCreationState(
    val isLoading:Boolean= false,
    val success: Boolean = false,
    val error:String= ""
)
