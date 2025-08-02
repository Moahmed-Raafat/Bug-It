package com.example.bugit.bug_creation.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import com.example.bugit.bug_creation.data.remote.BugModelClass
import com.example.bugit.bug_creation.domain.use_case.BugCreationUseCase
import com.example.bugit.common.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BugCreationViewModel @Inject constructor(private val bugCreationUseCase: BugCreationUseCase) :
    ViewModel()
{
    private val _state= MutableStateFlow(BugCreationState())
    var state: StateFlow<BugCreationState> = _state

    fun bugCreation(bugModelClass: BugModelClass)= viewModelScope.launch(Dispatchers.IO) {
        bugCreationUseCase(bugModelClass).collect {
            when(it)
            {
                is Resource.Loading -> {
                    _state.value= BugCreationState(isLoading = true)
                }
                is Resource.Error -> {
                    _state.value= BugCreationState(error = it.message ?: "An unexpected error occurred")
                }
                is Resource.Success -> {
                    _state.value= BugCreationState(success = it.data ?: false)
                }
            }
        }
    }

    fun resetState() {
        _state.value = BugCreationState()
    }
}