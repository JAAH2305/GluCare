package com.glucare.data
import androidx.room.withTransaction
import com.glucare.ui.screens.*
import kotlinx.coroutines.flow.*
class HealthRepository(private val db: AppDatabase) {
    private val account = kotlinx.coroutines.flow.MutableStateFlow(0L)
    fun select(id: Long) { account.value = id }
    private fun uid(): Long = account.value.also { require(it > 0) }
    val meals = db.mealDao().observeAll().combine(account) { rows, id -> rows.filter { it.userId == id } }
    val meds = db.medicationDao().observeAll().combine(account) { rows, id -> rows.filter { it.userId == id } }
    val doses = db.doseDao().observeAll().combine(meds) { rows, items -> rows.filter { r -> items.any { it.medicationId == r.medicationId } } }
    suspend fun saveMeal(item: MealEntity): Long = if(item.mealId == 0L) db.mealDao().insert(item.copy(userId=uid())) else { require(meals.first().any { it.mealId == item.mealId }); db.mealDao().update(item.copy(userId=uid())); item.mealId }
    suspend fun deleteMeal(id: Long) { require(meals.first().any { it.mealId == id }); db.mealDao().deleteById(id) }
    suspend fun saveMed(item: MedicationEntity): Long = if(item.medicationId == 0L) db.medicationDao().insert(item.copy(userId=uid())) else { require(meds.first().any { it.medicationId == item.medicationId }); db.medicationDao().update(item.copy(userId=uid())); item.medicationId }
    suspend fun deleteMed(id: Long) { require(meds.first().any { it.medicationId == id }); db.medicationDao().deleteById(id) }
    suspend fun toggleDose(id: Long, time: Long) { require(meds.first().any { it.medicationId == id }); db.withTransaction { val old = doses.first().find { it.medicationId == id && it.scheduledTime == time }; if(old == null) db.doseDao().insert(DoseEntity(medicationId=id,linkedReadingId=null,scheduledTime=time,doseStatus="Taken",takenAt=System.currentTimeMillis())) else db.doseDao().delete(old) } }
    val readings = db.glucoseDao().observeAll().combine(account) { rows, id -> rows.filter { it.userId == id }.map { GlucoseReading(it.readingId,it.glucoseValue,it.recordedAt,it.mealTag,it.notes.orEmpty()) } }
    val activities = db.activityDao().observeAll().combine(account) { rows, id -> rows.filter { it.userId == id }.map { ActivityItem(it.activityId,it.activityType,it.icon,it.durationMinutes,it.caloriesBurned,it.stepCount ?: 0,it.heartRate,it.dateLabel,it.fullDateSubtitle,it.time,it.notes.orEmpty()) } }
    suspend fun addGlucose(value: Int, timestamp: Long, tag: String?, notes: String): Long = db.withTransaction { db.glucoseDao().insert(GlucoseEntity(userId=uid(),glucoseValue=value,recordedAt=timestamp,mealTag=tag,notes=notes)) }
    suspend fun updateGlucose(r: GlucoseReading) = db.glucoseDao().update(GlucoseEntity(r.id,uid(),r.value,r.timestamp,r.tag,r.notes))
    suspend fun deleteGlucose(id: Long) = db.glucoseDao().deleteById(id)
    suspend fun saveActivity(a: ActivityItem, edit: Boolean) = db.withTransaction {
        val row = ActivityEntity(if(edit) a.id else 0,uid(),a.name,a.durationMinutes,a.calories,a.steps,System.currentTimeMillis(),a.notes,a.icon,a.heartRate,a.dateLabel,a.fullDateSubtitle,a.time)
        if(edit) db.activityDao().update(row) else { db.activityDao().insert(row); Unit }
    }
    suspend fun deleteActivity(id: Long) = db.activityDao().deleteById(id)
}
