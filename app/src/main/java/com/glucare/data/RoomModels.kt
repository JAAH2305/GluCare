package com.glucare.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "user_profiles", indices = [Index(value = ["email"], unique = true)])
data class UserProfileEntity(@PrimaryKey(autoGenerate = true) val userId: Long = 0, val fullName: String, val email: String, val age: Int, val heightCm: Float, val weightKg: Float, val diabetesType: String)

@Dao
interface UserProfileDao {
    @Query("SELECT * FROM user_profiles WHERE email = :email LIMIT 1") suspend fun findEmail(email: String): UserProfileEntity?
    @Query("SELECT * FROM user_profiles ORDER BY userId DESC") fun observeAll(): Flow<List<UserProfileEntity>>
    @Insert(onConflict = OnConflictStrategy.ABORT) suspend fun insert(item: UserProfileEntity): Long
    @Update suspend fun update(item: UserProfileEntity)
    @Delete suspend fun delete(item: UserProfileEntity)
    @Query("DELETE FROM user_profiles WHERE userId = :id") suspend fun deleteById(id: Long)
    @Query("SELECT * FROM user_profiles WHERE userId = :id") suspend fun find(id: Long): UserProfileEntity?
}

@Entity(tableName = "glucose_readings", foreignKeys = [ForeignKey(entity = UserProfileEntity::class, parentColumns = ["userId"], childColumns = ["userId"], onDelete = ForeignKey.CASCADE)], indices = [Index("userId")])
data class GlucoseEntity(@PrimaryKey(autoGenerate = true) val readingId: Long = 0, val userId: Long, val glucoseValue: Int, val recordedAt: Long, val mealTag: String?, val notes: String?)

@Dao
interface GlucoseDao {
    @Query("SELECT * FROM glucose_readings ORDER BY readingId DESC") fun observeAll(): Flow<List<GlucoseEntity>>
    @Insert(onConflict = OnConflictStrategy.ABORT) suspend fun insert(item: GlucoseEntity): Long
    @Update suspend fun update(item: GlucoseEntity)
    @Delete suspend fun delete(item: GlucoseEntity)
    @Query("DELETE FROM glucose_readings WHERE readingId = :id") suspend fun deleteById(id: Long)
}

@Entity(tableName = "meal_logs", foreignKeys = [ForeignKey(entity = UserProfileEntity::class, parentColumns = ["userId"], childColumns = ["userId"], onDelete = ForeignKey.CASCADE)], indices = [Index("userId")])
data class MealEntity(@PrimaryKey(autoGenerate = true) val mealId: Long = 0, val userId: Long, val mealCategory: String, val foodDescription: String, val portionSize: String, val loggedAt: Long)

@Dao
interface MealDao {
    @Query("SELECT * FROM meal_logs ORDER BY mealId DESC") fun observeAll(): Flow<List<MealEntity>>
    @Insert(onConflict = OnConflictStrategy.ABORT) suspend fun insert(item: MealEntity): Long
    @Update suspend fun update(item: MealEntity)
    @Delete suspend fun delete(item: MealEntity)
    @Query("DELETE FROM meal_logs WHERE mealId = :id") suspend fun deleteById(id: Long)
}

@Entity(tableName = "physical_activities", foreignKeys = [ForeignKey(entity = UserProfileEntity::class, parentColumns = ["userId"], childColumns = ["userId"], onDelete = ForeignKey.CASCADE)], indices = [Index("userId")])
data class ActivityEntity(@PrimaryKey(autoGenerate = true) val activityId: Long = 0, val userId: Long, val activityType: String, val durationMinutes: Int, val caloriesBurned: Int, val stepCount: Int?, val performedAt: Long, val notes: String?, val icon: String = "🏃", val heartRate: Int? = null, val dateLabel: String = "", val fullDateSubtitle: String = "", val time: String = "")

@Dao
interface ActivityDao {
    @Query("SELECT * FROM physical_activities ORDER BY activityId DESC") fun observeAll(): Flow<List<ActivityEntity>>
    @Insert(onConflict = OnConflictStrategy.ABORT) suspend fun insert(item: ActivityEntity): Long
    @Update suspend fun update(item: ActivityEntity)
    @Delete suspend fun delete(item: ActivityEntity)
    @Query("DELETE FROM physical_activities WHERE activityId = :id") suspend fun deleteById(id: Long)
}

@Entity(tableName = "medications", foreignKeys = [ForeignKey(entity = UserProfileEntity::class, parentColumns = ["userId"], childColumns = ["userId"], onDelete = ForeignKey.CASCADE)], indices = [Index("userId")])
data class MedicationEntity(@PrimaryKey(autoGenerate = true) val medicationId: Long = 0, val userId: Long, val medicationName: String, val medicationType: String, val dosageAmount: String, val intakeFrequency: String, val instructions: String?)

@Dao
interface MedicationDao {
    @Query("SELECT * FROM medications ORDER BY medicationId DESC") fun observeAll(): Flow<List<MedicationEntity>>
    @Insert(onConflict = OnConflictStrategy.ABORT) suspend fun insert(item: MedicationEntity): Long
    @Update suspend fun update(item: MedicationEntity)
    @Delete suspend fun delete(item: MedicationEntity)
    @Query("DELETE FROM medications WHERE medicationId = :id") suspend fun deleteById(id: Long)
}

@Entity(tableName = "medication_doses", foreignKeys = [ForeignKey(entity = MedicationEntity::class, parentColumns = ["medicationId"], childColumns = ["medicationId"], onDelete = ForeignKey.CASCADE), ForeignKey(entity = GlucoseEntity::class, parentColumns = ["readingId"], childColumns = ["linkedReadingId"], onDelete = ForeignKey.SET_NULL)], indices = [Index("medicationId"), Index("linkedReadingId")])
data class DoseEntity(@PrimaryKey(autoGenerate = true) val doseId: Long = 0, val medicationId: Long, val linkedReadingId: Long?, val scheduledTime: Long, val doseStatus: String, val takenAt: Long?)

@Dao
interface DoseDao {
    @Query("SELECT * FROM medication_doses ORDER BY doseId DESC") fun observeAll(): Flow<List<DoseEntity>>
    @Insert(onConflict = OnConflictStrategy.ABORT) suspend fun insert(item: DoseEntity): Long
    @Update suspend fun update(item: DoseEntity)
    @Delete suspend fun delete(item: DoseEntity)
    @Query("DELETE FROM medication_doses WHERE doseId = :id") suspend fun deleteById(id: Long)
}

@Entity(tableName = "daily_reminders", foreignKeys = [ForeignKey(entity = UserProfileEntity::class, parentColumns = ["userId"], childColumns = ["userId"], onDelete = ForeignKey.CASCADE)], indices = [Index("userId")])
data class ReminderEntity(@PrimaryKey(autoGenerate = true) val reminderId: Long = 0, val userId: Long, val reminderTitle: String, val reminderCategory: String, val timeInMinutes: Int, val repeatDays: String, val minutesBefore: Int, val isEnabled: Boolean)

@Dao
interface ReminderDao {
    @Query("SELECT * FROM daily_reminders ORDER BY reminderId DESC") fun observeAll(): Flow<List<ReminderEntity>>
    @Insert(onConflict = OnConflictStrategy.ABORT) suspend fun insert(item: ReminderEntity): Long
    @Update suspend fun update(item: ReminderEntity)
    @Delete suspend fun delete(item: ReminderEntity)
    @Query("DELETE FROM daily_reminders WHERE reminderId = :id") suspend fun deleteById(id: Long)
}

