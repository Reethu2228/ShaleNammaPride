package `in`.shale.nammapride.core.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import `in`.shale.nammapride.core.model.AchievementCategory
import `in`.shale.nammapride.core.model.FeedbackCategory
import `in`.shale.nammapride.core.model.FeedbackStatus
import `in`.shale.nammapride.core.model.GalleryCategory

@Entity(tableName = "meals")
data class MealEntity(
    @PrimaryKey val id: String,
    val schoolId: String,
    val menu: String,
    val imageUrl: String,
    val date: String,
    val uploadedAt: Long
)

@Entity(tableName = "gallery")
data class GalleryEntity(
    @PrimaryKey val id: String,
    val schoolId: String,
    val imageUrl: String,
    val caption: String,
    val category: GalleryCategory,
    val createdAt: Long
)

@Entity(tableName = "achievements")
data class AchievementEntity(
    @PrimaryKey val id: String,
    val schoolId: String,
    val studentName: String,
    val title: String,
    val description: String,
    val imageUrl: String,
    val category: AchievementCategory,
    val achievedAt: Long
)

@Entity(tableName = "cached_feedback")
data class FeedbackEntity(
    @PrimaryKey val id: String,
    val schoolId: String,
    val category: FeedbackCategory,
    val message: String,
    val displayName: String?,
    val anonymous: Boolean,
    val adminReply: String?,
    val status: FeedbackStatus,
    val createdAt: Long
)
