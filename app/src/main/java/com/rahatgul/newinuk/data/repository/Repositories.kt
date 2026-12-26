package com.rahatgul.newinuk.data.repository

import com.rahatgul.newinuk.data.local.*
import com.rahatgul.newinuk.data.model.*
import com.rahatgul.newinuk.data.remote.FirebaseDataSource
import com.rahatgul.newinuk.domain.SettlementChecklistGenerator
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProfileRepository @Inject constructor(private val dao: ProfileDao) {
    fun observe(): Flow<UserProfile?> = dao.observe()
    suspend fun save(profile: UserProfile) = dao.save(profile)
}

@Singleton
class ChecklistRepository @Inject constructor(private val dao: ChecklistDao) {
    fun observe(): Flow<List<ChecklistTask>> = dao.observe()

    /** Regenerate plan for a new profile while preserving completed tasks. */
    suspend fun regenerate(profile: UserProfile, existing: List<ChecklistTask>) {
        val doneIds = existing.filter { it.done }.associateBy { it.id }
        val fresh = SettlementChecklistGenerator.generate(profile).map { task ->
            doneIds[task.id]?.let { task.copy(done = true, doneEpochDay = it.doneEpochDay) } ?: task
        }
        dao.clear(); dao.insertAll(fresh)
    }

    suspend fun setDone(id: String, done: Boolean) =
        dao.setDone(id, done, if (done) LocalDate.now().toEpochDay() else null)
}

@Singleton
class DocumentRepository @Inject constructor(private val dao: DocumentDao) {
    fun observe(): Flow<List<VaultDocument>> = dao.observe()
    suspend fun save(doc: VaultDocument) = dao.save(doc)
    suspend fun delete(doc: VaultDocument) = dao.delete(doc)
}

@Singleton
class PlaceRepository @Inject constructor(private val remote: FirebaseDataSource) {
    fun places(city: String): Flow<List<Place>> = remote.placesInCity(city)
    suspend fun report(name: String, area: String, city: String, note: String) =
        remote.reportPlace(name, area, city, note)
}
