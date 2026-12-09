package com.glucare.data
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import com.glucare.ui.screens.*
class HealthViewModel(app: Application): AndroidViewModel(app) {
    private val db = AppDatabase.get(app)
    private val repo = HealthRepository(db)
    private val credentials = app.getSharedPreferences("local_credentials", 0)
    private fun hash(password: String, salt: ByteArray): String = android.util.Base64.encodeToString(javax.crypto.SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(javax.crypto.spec.PBEKeySpec(password.toCharArray(), salt, 120000, 256)).encoded, android.util.Base64.NO_WRAP)
    fun signup(name:String,email:String,password:String,done:()->Unit) = runAction {
        val key = email.trim().lowercase(java.util.Locale.ROOT)
        if(db.userProfileDao().findEmail(key) != null) { _error.value="Email already registered"; return@runAction }
        val salt = ByteArray(16).also { java.security.SecureRandom().nextBytes(it) }
        val encoded = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Default) { hash(password,salt) }
        val id = db.userProfileDao().insert(UserProfileEntity(fullName=name,email=key,age=0,heightCm=0f,weightKg=0f,diabetesType="Unspecified"))
        credentials.edit().putString(key,android.util.Base64.encodeToString(salt,android.util.Base64.NO_WRAP)+":"+encoded).apply()
        repo.select(id); done()
    }
    fun login(email:String,password:String,done:(String,String)->Unit) = runAction {
        val key=email.trim().lowercase(java.util.Locale.ROOT)
        val row=db.userProfileDao().findEmail(key)
        val saved=credentials.getString(key,null)?.split(":")
        if(row == null || saved == null || saved.size != 2 || !kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Default) { hash(password,android.util.Base64.decode(saved[0],android.util.Base64.NO_WRAP)) == saved[1] }) { _error.value="Invalid email or password"; return@runAction }
        repo.select(row.userId); done(row.fullName,key)
    }
    fun logout() { repo.select(0) }
    val meals = repo.meals.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
    val meds = repo.meds.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
    val doses = repo.doses.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
    fun saveMeal(item:MealEntity,done:(Long)->Unit) = runAction { done(repo.saveMeal(item)) }
    fun deleteMeal(id:Long,done:()->Unit) = runAction { repo.deleteMeal(id); done() }
    fun saveMed(item:MedicationEntity,done:(Long)->Unit) = runAction { done(repo.saveMed(item)) }
    fun deleteMed(id:Long,done:()->Unit) = runAction { repo.deleteMed(id); done() }
    fun toggleDose(id:Long,time:Long) = runAction { repo.toggleDose(id,time) }

    val readings = repo.readings.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
    val activities = repo.activities.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()
    fun clearError() { _error.value = null }
    private fun runAction(action: suspend () -> Unit) { viewModelScope.launch { try { action() } catch(e: kotlinx.coroutines.CancellationException) { throw e } catch(e: Exception) { _error.value = "Could not save changes. Please try again." } } }
    fun add(value:Int,time:Long,tag:String?,notes:String,done:(Long)->Unit) = runAction { done(repo.addGlucose(value,time,tag,notes)) }
    fun update(r:GlucoseReading,done:()->Unit) = runAction { repo.updateGlucose(r); done() }
    fun delete(id:Long,done:()->Unit) = runAction { repo.deleteGlucose(id); done() }
    fun saveActivity(a:ActivityItem,edit:Boolean,done:()->Unit) = runAction { repo.saveActivity(a,edit); done() }
    fun deleteActivity(id:Long,done:()->Unit) = runAction { repo.deleteActivity(id); done() }
}
