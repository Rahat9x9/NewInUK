package com.rahatgul.newinuk.data.local

import androidx.room.*
import com.rahatgul.newinuk.data.model.*
import kotlinx.coroutines.flow.Flow

@Dao interface ProfileDao {
    @Query("SELECT * FROM profile WHERE id='me'") fun observe(): Flow<UserProfile?>
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun save(p: UserProfile)
}
@Dao interface ChecklistDao {
    @Query("SELECT * FROM checklist_tasks ORDER BY dueAfterArrivalDays, priority")
    fun observe(): Flow<List<ChecklistTask>>
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertAll(tasks: List<ChecklistTask>)
    @Query("UPDATE checklist_tasks SET done=:done, doneEpochDay=:day WHERE id=:id")
    suspend fun setDone(id: String, done: Boolean, day: Long?)
    @Query("DELETE FROM checklist_tasks") suspend fun clear()
}
@Dao interface DocumentDao {
    @Query("SELECT * FROM documents ORDER BY expiryEpochDay IS NULL, expiryEpochDay")
    fun observe(): Flow<List<VaultDocument>>
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun save(d: VaultDocument)
    @Delete suspend fun delete(d: VaultDocument)
}

class Converters {
    @TypeConverter fun visaToString(v: VisaType) = v.name
    @TypeConverter fun stringToVisa(s: String) = VisaType.valueOf(s)
    @TypeConverter fun langToString(v: AppLanguage) = v.name
    @TypeConverter fun stringToLang(s: String) = AppLanguage.valueOf(s)
    @TypeConverter fun catToString(v: TaskCategory) = v.name
    @TypeConverter fun stringToCat(s: String) = TaskCategory.valueOf(s)
    @TypeConverter fun priToString(v: TaskPriority) = v.name
    @TypeConverter fun stringToPri(s: String) = TaskPriority.valueOf(s)
    @TypeConverter fun docToString(v: DocumentType) = v.name
    @TypeConverter fun stringToDoc(s: String) = DocumentType.valueOf(s)
}

@Database(entities = [UserProfile::class, ChecklistTask::class, VaultDocument::class],
    version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun profileDao(): ProfileDao
    abstract fun checklistDao(): ChecklistDao
    abstract fun documentDao(): DocumentDao
}
