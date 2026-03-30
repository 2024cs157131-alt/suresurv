package com.earn.surveys.MobiEarn.presentation.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.earn.surveys.MobiEarn.domain.useCases.GetSurveysUseCases
import com.earn.surveys.MobiEarn.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
open class GetSurveysViewModel @Inject constructor(
    private val getSurveysUseCases: GetSurveysUseCases,
) : ViewModel() {
    private val _state = MutableStateFlow(WaziSurveysViewModelState())
    val state = _state.asStateFlow()

    init {
        getSurveys()
    }


    private fun getSurveys() {
        getSurveysUseCases().onEach { result ->
            when (result) {
                is Resource.Loading -> {
                    _state.update {
                        it.copy(
                            isLoading = result.isLoading
                        )
                    }
                }

                is Resource.Error -> {
                    _state.update {
                        it.copy(
                            message = result.errorMessage ?: "Unexpected error occurred"
                        )
                    }
                }

                is Resource.Success -> {
                    _state.update {
                        it.copy(
                            data = result.data
                        )
                    }
                }
            }
        }.launchIn(viewModelScope)
    }
}

