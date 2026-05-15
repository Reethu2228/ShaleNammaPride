package `in`.shale.nammapride.feature.feedback

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import `in`.shale.nammapride.core.data.FeedbackRepository
import `in`.shale.nammapride.core.model.Feedback
import `in`.shale.nammapride.core.model.FeedbackCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class FeedbackFormState(
    val category: FeedbackCategory = FeedbackCategory.Suggestions,
    val message: String = "",
    val name: String = "",
    val anonymous: Boolean = true,
    val status: String? = null
)

@HiltViewModel
class FeedbackViewModel @Inject constructor(
    private val repository: FeedbackRepository
) : ViewModel() {
    private val _form = MutableStateFlow(FeedbackFormState())
    val form = _form.asStateFlow()

    fun updateMessage(value: String) = _form.tryEmit(_form.value.copy(message = value, status = null))
    fun updateName(value: String) = _form.tryEmit(_form.value.copy(name = value, status = null))
    fun updateAnonymous(value: Boolean) = _form.tryEmit(_form.value.copy(anonymous = value, status = null))
    fun updateCategory(value: FeedbackCategory) = _form.tryEmit(_form.value.copy(category = value, status = null))

    fun submit() {
        val current = _form.value
        viewModelScope.launch {
            runCatching {
                repository.submit(
                    Feedback(
                        schoolId = "demo-school",
                        category = current.category,
                        message = current.message,
                        displayName = current.name.takeIf { !current.anonymous },
                        anonymous = current.anonymous
                    )
                )
            }.onSuccess {
                _form.value = FeedbackFormState(status = "Feedback sent")
            }.onFailure {
                _form.value = current.copy(status = it.message ?: "Unable to send feedback")
            }
        }
    }
}
