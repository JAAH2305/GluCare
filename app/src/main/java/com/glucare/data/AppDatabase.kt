package com.glucare.data
import android.content.Context
import androidx.room.*

@Database(entities = [UserProfileEntity::class, GlucoseEntity::class, MealEntity::class, ActivityEntity::class, MedicationEntity::class, DoseEntity::class, ReminderEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userProfileDao(): UserProfileDao
    abstract fun glucoseDao(): GlucoseDao
    abstract fun mealDao(): MealDao
    abstract fun activityDao(): ActivityDao
    abstract fun medicationDao(): MedicationDao
    abstract fun doseDao(): DoseDao
    abstract fun reminderDao(): ReminderDao
    companion object {
        @Volatile private var instance: AppDatabase? = null
        fun get(context: Context): AppDatabase = instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(context.applicationContext, AppDatabase::class.java, "glucare.db").build().also { instance = it }
        }
    }
}
