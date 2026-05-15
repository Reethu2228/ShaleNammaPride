package `in`.shale.nammapride.core.data

import `in`.shale.nammapride.core.model.Achievement
import `in`.shale.nammapride.core.model.Feedback
import `in`.shale.nammapride.core.model.GalleryImage
import `in`.shale.nammapride.core.model.Meal

fun MealEntity.toModel() = Meal(id, schoolId, menu, imageUrl, date, uploadedAt)
fun Meal.toEntity() = MealEntity(id, schoolId, menu, imageUrl, date, uploadedAt)

fun GalleryEntity.toModel() = GalleryImage(id, schoolId, imageUrl, caption, category, createdAt)
fun GalleryImage.toEntity() = GalleryEntity(id, schoolId, imageUrl, caption, category, createdAt)

fun AchievementEntity.toModel() = Achievement(id, schoolId, studentName, title, description, imageUrl, category, achievedAt)
fun Achievement.toEntity() = AchievementEntity(id, schoolId, studentName, title, description, imageUrl, category, achievedAt)

fun FeedbackEntity.toModel() = Feedback(id, schoolId, category, message, displayName, anonymous, adminReply, status, createdAt)
fun Feedback.toEntity() = FeedbackEntity(id, schoolId, category, message, displayName, anonymous, adminReply, status, createdAt)
