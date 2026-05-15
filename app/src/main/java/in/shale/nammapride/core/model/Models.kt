package `in`.shale.nammapride.core.model

enum class Language { English, Kannada }
enum class AdminRole { Headmaster, SdmcMember }
enum class FeedbackCategory { MealQuality, Cleanliness, Infrastructure, TeacherSupport, Suggestions }
enum class FeedbackStatus { Open, Resolved }
enum class GalleryCategory { Labs, Library, Classrooms, Toilets, Playground, DrinkingWater }
enum class AchievementCategory { StudentOfWeek, Sports, Academic, Talent }

data class Meal(
    val id: String = "",
    val schoolId: String = "",
    val menu: String = "",
    val imageUrl: String = "",
    val date: String = "",
    val uploadedAt: Long = 0L
)

data class GalleryImage(
    val id: String = "",
    val schoolId: String = "",
    val imageUrl: String = "",
    val caption: String = "",
    val category: GalleryCategory = GalleryCategory.Classrooms,
    val createdAt: Long = 0L
)

data class Achievement(
    val id: String = "",
    val schoolId: String = "",
    val studentName: String = "",
    val title: String = "",
    val description: String = "",
    val imageUrl: String = "",
    val category: AchievementCategory = AchievementCategory.StudentOfWeek,
    val achievedAt: Long = 0L
)

data class Feedback(
    val id: String = "",
    val schoolId: String = "",
    val category: FeedbackCategory = FeedbackCategory.Suggestions,
    val message: String = "",
    val displayName: String? = null,
    val anonymous: Boolean = true,
    val adminReply: String? = null,
    val status: FeedbackStatus = FeedbackStatus.Open,
    val createdAt: Long = 0L
)

data class AdminSession(
    val uid: String,
    val phone: String,
    val schoolId: String,
    val role: AdminRole,
    val approved: Boolean
)
