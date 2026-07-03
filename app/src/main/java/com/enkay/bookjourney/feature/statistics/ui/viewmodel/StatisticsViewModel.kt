package com.enkay.bookjourney.feature.statistics.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enkay.bookjourney.domain.usecase.library.LibraryUseCases
import com.enkay.bookjourney.feature.statistics.ui.state.StatisticsUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlinx.coroutines.flow.collectLatest

@HiltViewModel
class StatisticsViewModel @Inject constructor(

    private val useCases: LibraryUseCases

) : ViewModel() {

    private val _uiState =
        MutableStateFlow(StatisticsUiState())

    val uiState =
        _uiState.asStateFlow()

    init {

        observeStatistics()

    }

    private fun observeStatistics() {

        viewModelScope.launch {

            useCases.getBooks()

                .collectLatest {

                    try {

                        _uiState.value =
                            StatisticsUiState(

                                isLoading = false,

                                statistics =
                                    useCases.getLibraryStatistics()

                            )

                    } catch (e: Exception) {

                        _uiState.value =
                            StatisticsUiState(

                                isLoading = false,

                                error = e.message

                            )

                    }

                }

        }

    }

}