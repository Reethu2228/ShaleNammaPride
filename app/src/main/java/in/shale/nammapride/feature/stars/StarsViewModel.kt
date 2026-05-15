package `in`.shale.nammapride.feature.stars

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import `in`.shale.nammapride.core.data.AchievementRepository
import `in`.shale.nammapride.core.data.UserPreferences
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class StarsViewModel @Inject constructor(
    private val repository: AchievementRepository,
    preferences: UserPreferences
) : ViewModel() {
    val achievements = preferences.schoolId.flatMapLatest { repository.achievements(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun refresh(schoolId: String = "demo-school") {
        viewModelScope.launch { runCatching { repository.refresh(schoolId) } }
    }
}
