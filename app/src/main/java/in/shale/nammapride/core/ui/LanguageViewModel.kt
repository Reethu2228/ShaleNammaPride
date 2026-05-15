package `in`.shale.nammapride.core.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import `in`.shale.nammapride.core.data.UserPreferences
import `in`.shale.nammapride.core.model.Language
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LanguageViewModel @Inject constructor(
    private val preferences: UserPreferences
) : ViewModel() {
    val language = preferences.language.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), Language.English)

    fun choose(language: Language) {
        viewModelScope.launch { preferences.setLanguage(language) }
    }
}
