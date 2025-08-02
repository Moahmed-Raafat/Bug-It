package com.example.bugit.home.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bugit.common.Resource
import com.example.bugit.home.domain.use_case.BugListUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BugListViewModel@Inject constructor(
    private val bugListUseCase: BugListUseCase) : ViewModel()
{

    private val _state= MutableStateFlow(BugListState())
    var state : StateFlow<BugListState> =_state

    init {
        getBugsList()
    }



    fun getBugsList()=viewModelScope.launch(Dispatchers.IO){
        bugListUseCase().collect{
            when(it) {
                is Resource.Success -> {
                    _state.value= BugListState(response = it.data ?: emptyList())
                }
                is Resource.Error -> {
                    _state.value= BugListState(error = it.message?: "An unexpected error occurred")
                }
                is Resource.Loading -> {
                    _state.value= BugListState(isLoading = true)
                }
            }
        }
    }



}