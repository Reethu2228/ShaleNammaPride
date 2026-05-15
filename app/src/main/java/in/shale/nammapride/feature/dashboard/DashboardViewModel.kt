package `in`.shale.nammapride.feature.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import `in`.shale.nammapride.core.data.AchievementRepository
import `in`.shale.nammapride.core.data.GalleryRepository
import `in`.shale.nammapride.core.data.MealRepository
import `in`.shale.nammapride.core.data.UserPreferences
import `in`.shale.nammapride.core.model.Achievement
import `in`.shale.nammapride.core.model.GalleryImage
import `in`.shale.nammapride.core.model.Meal
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.ExperimentalCoroutinesApi
import javax.inject.Inject

data class DashboardState(
    val latestMeal: Meal? = null,
    val stars: List<Achievement> = emptyList(),
    val gallery: List<GalleryImage> = emptyList(),
    val schoolId: String = "demo-school"
)

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val meals: MealRepository,
    private val galleryRepository: GalleryRepository,
    private val achievementRepository: AchievementRepository,
    preferences: UserPreferences
) : ViewModel() {
    val state = preferences.schoolId.flatMapLatest { schoolId ->
        combine(
            meals.latestMeal(schoolId),
            achievementRepository.achievements(schoolId),
            galleryRepository.gallery(schoolId)
        ) { meal, stars, gallery -> DashboardState(meal, stars.take(3), gallery.take(6), schoolId) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DashboardState())

    fun refresh() {
        viewModelScope.launch {
            val schoolId = state.value.schoolId
            runCatching {
                meals.refresh(schoolId)
                galleryRepository.refresh(schoolId)
                achievementRepository.refresh(schoolId)
            }
        }
    }
}
