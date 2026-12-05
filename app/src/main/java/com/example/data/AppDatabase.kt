package com.example.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "child_profile")
data class ChildProfileEntity(
    @PrimaryKey val id: Int = 1,
    val childName: String = "سارة",
    val childAge: Int = 6,
    val totalStars: Int = 20,
    val totalMinutes: Int = 0,
    val streakDays: Int = 1,
    val lastReadDayEpoch: Long = 0L,
    val soundEffectsEnabled: Boolean = true,
    val bedtimeModeEnabled: Boolean = false,
    val quizzesPassedCount: Int = 0
)

@Entity(tableName = "story_states")
data class StoryStateEntity(
    @PrimaryKey val storyId: String,
    val isBookmarked: Boolean = false,
    val isCompleted: Boolean = false,
    val completedCount: Int = 0,
    val lastReadAt: Long = 0L,
    val quizCompleted: Boolean = false,
    val bestQuizScore: Int = 0
)

@Entity(tableName = "custom_stories")
data class CustomStoryEntity(
    @PrimaryKey val id: String,
    val title: String,
    val subtitle: String,
    val ageGroupName: String,
    val categoryName: String,
    val accentName: String,
    val mascotName: String,
    val readingMinutes: Int,
    val moral: String,
    val pagesJson: String,
    val quizJson: String = "[]",
    val createdAt: Long = System.currentTimeMillis()
)

@Dao
interface ChildProfileDao {
    @Query("SELECT * FROM child_profile WHERE id = 1")
    fun observeProfile(): Flow<ChildProfileEntity?>

    @Query("SELECT * FROM child_profile WHERE id = 1")
    suspend fun getProfileOnce(): ChildProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProfile(profile: ChildProfileEntity)
}

@Dao
interface StoryStateDao {
    @Query("SELECT * FROM story_states")
    fun observeAllStates(): Flow<List<StoryStateEntity>>

    @Query("SELECT * FROM story_states WHERE storyId = :storyId")
    suspend fun getStateOnce(storyId: String): StoryStateEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertState(state: StoryStateEntity)
}

@Dao
interface CustomStoryDao {
    @Query("SELECT * FROM custom_stories ORDER BY createdAt DESC")
    fun observeAllCustomStories(): Flow<List<CustomStoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCustomStory(story: CustomStoryEntity)

    @Query("DELETE FROM custom_stories WHERE id = :id")
    suspend fun deleteCustomStoryById(id: String)
}

@Database(
    entities = [
        ChildProfileEntity::class,
        StoryStateEntity::class,
        CustomStoryEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun childProfileDao(): ChildProfileDao
    abstract fun storyStateDao(): StoryStateDao
    abstract fun customStoryDao(): CustomStoryDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "hekayati_local.db"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
