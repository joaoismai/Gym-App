package com.example.gymapp.data.repository

import com.example.gymapp.domain.model.UserProfile
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class UserRepository {

    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()

    private val uid: String
        get() = auth.currentUser?.uid
            ?: throw IllegalStateException("User not logged in")

    // 🔹 PERFIL
    suspend fun getProfile(): UserProfile {
        val doc = firestore.collection("users")
            .document(uid)
            .get()
            .await()

        return doc.toObject(UserProfile::class.java) ?: UserProfile()
    }

    suspend fun saveProfile(profile: UserProfile) {
        firestore.collection("users")
            .document(uid)
            .set(profile)
            .await()
    }

    // 🔹 CONTAR PLANOS
    suspend fun getPlansCount(): Int {
        return firestore.collection("users")
            .document(uid)
            .collection("plans")
            .get()
            .await()
            .size()
    }

    // 🔴 APAGAR CONTA
    suspend fun deleteAccount() {
        val userDoc = firestore.collection("users").document(uid)

        // 1️⃣ Apagar planos
        val plans = userDoc.collection("plans").get().await()
        plans.documents.forEach {
            it.reference.delete().await()
        }

        // 2️⃣ Apagar perfil
        userDoc.delete().await()

        // 3️⃣ Apagar conta Auth
        auth.currentUser?.delete()?.await()
    }
}
