package com.example.gymapp.data.repository

import com.example.gymapp.domain.model.PlanExercise
import com.example.gymapp.domain.model.TrainingPlan
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FirestorePlansRepository(
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance(),
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
) {

    private fun plansCollection() =
        firestore.collection("users")
            .document(auth.currentUser!!.uid)
            .collection("plans")

    // ✅ criar plano (com id fixo)
    suspend fun addPlan(plan: TrainingPlan): String {
        val docRef = plansCollection().document()
        val planWithId = plan.copy(id = docRef.id)
        docRef.set(planWithId).await()
        return docRef.id
    }

    // ✅ ir buscar TODOS os planos
    suspend fun getPlans(): List<TrainingPlan> {
        return plansCollection()
            .get()
            .await()
            .documents
            .mapNotNull { doc ->
                doc.toObject(TrainingPlan::class.java)
                    ?.copy(id = doc.id)
            }
    }
    // ✅ ir buscar UM plano pelo ID (NECESSÁRIO PARA O WORKOUT)
    suspend fun getPlanById(planId: String): TrainingPlan? {
        val doc = plansCollection()
            .document(planId)
            .get()
            .await()

        return doc.toObject(TrainingPlan::class.java)
            ?.copy(id = doc.id)
    }

    // ✅ adicionar exercício
    suspend fun addExerciseToPlan(
        planId: String,
        exercise: PlanExercise
    ) {
        val docRef = plansCollection().document(planId)
        val plan = docRef.get().await()
            .toObject(TrainingPlan::class.java) ?: return

        docRef.set(
            plan.copy(exercises = plan.exercises + exercise)
        ).await()
    }

    // 🗑️ REMOVER exercício do plano (NOVO)
    suspend fun removeExerciseFromPlan(
        planId: String,
        exerciseIndex: Int
    ) {
        val docRef = plansCollection().document(planId)
        val plan = docRef.get().await()
            .toObject(TrainingPlan::class.java) ?: return

        val updatedExercises = plan.exercises.toMutableList().apply {
            if (exerciseIndex in indices) removeAt(exerciseIndex)
        }

        docRef.set(
            plan.copy(exercises = updatedExercises)
        ).await()
    }

    // 🗑️ apagar plano
    suspend fun deletePlan(planId: String) {
        plansCollection()
            .document(planId)
            .delete()
            .await()
    }
}
