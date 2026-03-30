package com.earn.surveys.MobiEarn.presentation.viewModels

import androidx.lifecycle.ViewModel
import com.earn.surveys.MobiEarn.domain.useCases.GetPlansAndPaymentsDetails
import com.earn.surveys.MobiEarn.utils.Resource
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import javax.inject.Inject


@HiltViewModel
class GetPlansAndPaymentDetailsViewModel @Inject constructor(private val getPlansAndPaymentsDetails: GetPlansAndPaymentsDetails )
    : ViewModel() {
    private val _state = MutableStateFlow(PlansAndPaymentDetailsState())
    val state = _state.asStateFlow()


    init {
        getData()
    }

    private fun getData(){
        getPlansAndPaymentsDetails().onEach { results ->
            when(results){
                is Resource.Error -> {
                    _state.update {
                        it.copy(
                           message = results.errorMessage ?: "Unexpected error occurred"
                        )
                    }
                }
                is Resource.Loading -> {
                    _state.update {
                        it.copy(
                            isLoading = results.isLoading
                        )
                    }
                }
                is Resource.Success -> {
                    _state.update {
                        it.copy(
                            data = results.data
                        )
                    }
                }
            }
        }.launchIn(viewModelScope)
    }
}