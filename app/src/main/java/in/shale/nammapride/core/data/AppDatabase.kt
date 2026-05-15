package `in`.shale.nammapride.core.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        MealEntity::class,
        GalleryEntity::class,
        AchievementEntity::class,
        FeedbackEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun meals(): MealDao

    abstract fun gallery(): GalleryDao

    abstract fun achievements(): AchievementDao

    abstract fun feedback(): FeedbackDao
}
