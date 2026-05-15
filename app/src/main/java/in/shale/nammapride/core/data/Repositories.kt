package `in`.shale.nammapride.core.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.storage.FirebaseStorage
import `in`.shale.nammapride.core.model.Achievement
import `in`.shale.nammapride.core.model.AdminRole
import `in`.shale.nammapride.core.model.AdminSession
import `in`.shale.nammapride.core.model.Feedback
import `in`.shale.nammapride.core.model.GalleryImage
import `in`.shale.nammapride.core.model.Meal
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.time.LocalDate
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val auth: FirebaseAuth,
    private val database: FirebaseDatabase
) {
    fun signedInUid(): String? = auth.currentUser?.uid

    suspend fun adminSessionOrNull(): AdminSession? {
        val uid = signedInUid() ?: return null
        val snapshot = database.reference.child("adminProfiles").child(uid).get().await()
        val approved = snapshot.child("approved").getValue(Boolean::class.java) ?: false
        if (!approved) return null
        val schoolId = snapshot.child("schoolId").getValue(String::class.java) ?: return null
        val phone = auth.currentUser?.phoneNumber.orEmpty()
        val role = runCatching {
            AdminRole.valueOf(snapshot.child("role").getValue(String::class.java) ?: AdminRole.SdmcMember.name)
        }.getOrDefault(AdminRole.SdmcMember)
        return AdminSession(uid, phone, schoolId, role, approved)
    }
}

@Singleton
class MealRepository @Inject constructor(
    private val database: FirebaseDatabase,
    private val storage: FirebaseStorage,
    private val mealDao: MealDao
) {
    fun latestMeal(schoolId: String): Flow<Meal?> = mealDao.observeLatestMeal(schoolId).map { it?.toModel() }
    fun meals(schoolId: String): Flow<List<Meal>> = mealDao.observeMeals(schoolId).map { list -> list.map { it.toModel() } }

    suspend fun refresh(schoolId: String) {
        val snapshot = database.reference.child("schools/$schoolId/meals").get().await()
        val meals = snapshot.children.mapNotNull { child ->
            child.getValue(Meal::class.java)?.copy(id = child.key.orEmpty(), schoolId = schoolId)
        }
        mealDao.upsertAll(meals.map { it.toEntity() })
    }

    suspend fun uploadMealMetadata(schoolId: String, menu: String, imageUrl: String) {
        require(menu.isNotBlank()) { "Menu text is required" }
        val today = LocalDate.now().toString()
        val meal = Meal(
            id = today,
            schoolId = schoolId,
            menu = menu.trim(),
            imageUrl = imageUrl,
            date = today,
            uploadedAt = System.currentTimeMillis()
        )
        database.reference.child("schools/$schoolId/meals/$today").setValue(meal).await()
        mealDao.upsertAll(listOf(meal.toEntity()))
    }

    fun mealImagePath(schoolId: String, date: String): String = "schools/$schoolId/meals/$date.jpg"
    fun storageRef(path: String) = storage.reference.child(path)
}

@Singleton
class GalleryRepository @Inject constructor(
    private val database: FirebaseDatabase,
    private val galleryDao: GalleryDao
) {
    fun gallery(schoolId: String): Flow<List<GalleryImage>> =
        galleryDao.observeGallery(schoolId).map { list -> list.map { it.toModel() } }

    suspend fun refresh(schoolId: String) {
        val snapshot = database.reference.child("schools/$schoolId/gallery").get().await()
        val gallery = snapshot.children.mapNotNull { child ->
            child.getValue(GalleryImage::class.java)?.copy(id = child.key.orEmpty(), schoolId = schoolId)
        }
        galleryDao.upsertAll(gallery.map { it.toEntity() })
    }
}

@Singleton
class AchievementRepository @Inject constructor(
    private val database: FirebaseDatabase,
    private val achievementDao: AchievementDao
) {
    fun achievements(schoolId: String): Flow<List<Achievement>> =
        achievementDao.observeAchievements(schoolId).map { list -> list.map { it.toModel() } }

    suspend fun refresh(schoolId: String) {
        val snapshot = database.reference.child("schools/$schoolId/achievements").get().await()
        val achievements = snapshot.children.mapNotNull { child ->
            child.getValue(Achievement::class.java)?.copy(id = child.key.orEmpty(), schoolId = schoolId)
        }
        achievementDao.upsertAll(achievements.map { it.toEntity() })
    }
}

@Singleton
class FeedbackRepository @Inject constructor(
    private val database: FirebaseDatabase,
    private val feedbackDao: FeedbackDao
) {
    fun feedback(schoolId: String): Flow<List<Feedback>> =
        feedbackDao.observeFeedback(schoolId).map { list -> list.map { it.toModel() } }

    suspend fun submit(feedback: Feedback) {
        require(feedback.message.trim().length in 10..1000) { "Feedback must be 10-1000 characters" }
        val sanitized = feedback.copy(
            id = "",
            message = feedback.message.trim(),
            displayName = if (feedback.anonymous) null else feedback.displayName?.trim()?.take(60),
            createdAt = System.currentTimeMillis()
        )
        val ref = database.reference.child("schools/${feedback.schoolId}/feedback").push()
        ref.setValue(sanitized.copy(id = ref.key.orEmpty())).await()
    }
}
