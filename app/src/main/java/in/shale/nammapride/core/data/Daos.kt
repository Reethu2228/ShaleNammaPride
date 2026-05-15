package `in`.shale.nammapride.core.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MealDao {

    @Query("SELECT * FROM meals WHERE schoolId = :schoolId ORDER BY date DESC")
    fun observeMeals(schoolId: String): Flow<List<MealEntity>>

    @Query("SELECT * FROM meals WHERE schoolId = :schoolId ORDER BY date DESC LIMIT 1")
    fun observeLatestMeal(schoolId: String): Flow<MealEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(meals: List<MealEntity>)
}

@Dao
interface GalleryDao {

    @Query("SELECT * FROM gallery WHERE schoolId = :schoolId ORDER BY createdAt DESC")
    fun observeGallery(schoolId: String): Flow<List<GalleryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<GalleryEntity>)
}

@Dao
interface AchievementDao {

    @Query("SELECT * FROM achievements WHERE schoolId = :schoolId ORDER BY achievedAt DESC")
    fun observeAchievements(schoolId: String): Flow<List<AchievementEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<AchievementEntity>)
}

@Dao
interface FeedbackDao {

    @Query("SELECT * FROM cached_feedback WHERE schoolId = :schoolId ORDER BY createdAt DESC")
    fun observeFeedback(schoolId: String): Flow<List<FeedbackEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(feedback: FeedbackEntity)
}
