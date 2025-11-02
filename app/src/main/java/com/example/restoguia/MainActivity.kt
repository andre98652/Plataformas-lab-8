package com.example.restoguia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.restoguia.ui.ThemeSettingsScreen
import com.example.restoguia.ui.ThemeViewModel
import com.example.restoguia.ui.ThemeViewModelFactory
import com.example.restoguia.ui.theme.RestoGuiaTheme
import androidx.compose.runtime.collectAsState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Inyectamos el ViewModel con el factory que pasa el contexto al repo
            val vm: ThemeViewModel = viewModel(factory = ThemeViewModelFactory(applicationContext))
            val state = vm.uiState.collectAsState().value

            RestoGuiaTheme(darkTheme = state.darkTheme) {
                ThemeSettingsScreen(
                    isDark = state.darkTheme,
                    onToggle = { vm.toggleTheme(it) }
                )
            }
        }
    }
}
