package com.example.restoguia.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.restoguia.data.ThemeRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class ThemeUiState(val darkTheme: Boolean = false)

class ThemeViewModel(private val repo: ThemeRepository) : ViewModel() {

    val uiState: StateFlow<ThemeUiState> =
        repo.isDarkTheme
            .map { ThemeUiState(darkTheme = it) }
            .stateIn(viewModelScope, SharingStarted.Eagerly, ThemeUiState())

    fun toggleTheme(newValue: Boolean) {
        viewModelScope.launch {
            repo.setDarkTheme(newValue)
        }
    }
}
