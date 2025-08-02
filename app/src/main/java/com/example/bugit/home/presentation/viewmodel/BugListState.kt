package com.example.bugit.home.presentation.viewmodel

import com.example.bugit.home.data.remote.BugsListModelClass

data class BugListState(
    val isLoading:Boolean= false,
    val response:List<BugsListModelClass> = emptyList(),
    val error:String= ""
)
