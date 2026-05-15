package `in`.shale.nammapride.feature.meals

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import `in`.shale.nammapride.core.data.MealRepository
import `in`.shale.nammapride.core.data.UserPreferences
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class MealsViewModel @Inject constructor(
    private val repository: MealRepository,
    preferences: UserPreferences
) : ViewModel() {
    val meals = preferences.schoolId.flatMapLatest { repository.meals(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun refresh(schoolId: String = "demo-school") {
        viewModelScope.launch { runCatching { repository.refresh(schoolId) } }
    }
}
