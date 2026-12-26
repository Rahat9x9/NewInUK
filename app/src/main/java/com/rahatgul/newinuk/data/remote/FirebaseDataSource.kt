package com.rahatgul.newinuk.data.remote

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.rahatgul.newinuk.data.model.Place
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

/**
 * Remote data: community-verified places and (optional) encrypted backup.
 * Personal documents are NEVER uploaded by default — the vault is on-device.
 * Place data is curated: halal status changes require evidence + review,
 * so the app can never drift into guessing.
 */
class FirebaseDataSource(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore,
) {
    suspend fun signInAnonymously() {
        if (auth.currentUser == null) auth.signInAnonymously().await()
    }

    fun placesInCity(city: String): Flow<List<Place>> = callbackFlow {
        val reg = firestore.collection("places")
            .whereEqualTo("city", city)
            .addSnapshotListener { snap, error ->
                if (error != null) { trySend(emptyList()); return@addSnapshotListener }
                trySend(snap?.documents?.mapNotNull { it.toObject(Place::class.java) } ?: emptyList())
            }
        awaitClose { reg.remove() }
    }

    /** User reports a place; it enters review as UNVERIFIED, never auto-halal. */
    suspend fun reportPlace(name: String, area: String, city: String, evidenceNote: String) {
        signInAnonymously()
        firestore.collection("place_reports").add(mapOf(
            "name" to name, "area" to area, "city" to city,
            "evidenceNote" to evidenceNote, "status" to "UNVERIFIED",
            "reportedBy" to (auth.currentUser?.uid ?: "anon"),
        )).await()
    }
}
