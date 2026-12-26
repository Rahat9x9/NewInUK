package com.rahatgul.newinuk.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class TaskCategory { DOCUMENTS, MONEY, HOUSING, HEALTH, WORK, TRANSPORT, COMMUNITY }
enum class TaskPriority { CRITICAL, HIGH, NORMAL }

@Entity(tableName = "checklist_tasks")
data class ChecklistTask(
    @PrimaryKey val id: String,
    val titleEn: String,
    val titleUr: String,
    val detailEn: String,
    val detailUr: String,
    val category: TaskCategory,
    val priority: TaskPriority,
    /** Days after arrival this should ideally be done by. Negative = before arrival. */
    val dueAfterArrivalDays: Int,
    val officialUrl: String? = null,
    val done: Boolean = false,
    val doneEpochDay: Long? = null,
) {
    fun title(lang: AppLanguage) = if (lang == AppLanguage.URDU) titleUr else titleEn
    fun detail(lang: AppLanguage) = if (lang == AppLanguage.URDU) detailUr else detailEn
    fun isOverdue(todayEpochDay: Long, arrivalEpochDay: Long): Boolean =
        !done && todayEpochDay > arrivalEpochDay + dueAfterArrivalDays
}
