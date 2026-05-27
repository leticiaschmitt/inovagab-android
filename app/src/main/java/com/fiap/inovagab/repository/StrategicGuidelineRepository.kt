package com.fiap.inovagab.repository

import com.fiap.inovagab.model.StrategicGuideline
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class StrategicGuidelineRepository {

    private val firestore = FirebaseFirestore.getInstance()

    suspend fun createGuideline(guideline: StrategicGuideline): Result<Unit> {
        return try {
            firestore.collection("strategic_guidelines")
                .add(guideline)
                .await()

            Result.success(Unit)
        } catch (exception: Exception) {
            Result.failure(exception)
        }
    }

    suspend fun getGuidelines(): Result<List<StrategicGuideline>> {
        return try {
            val snapshot = firestore.collection("strategic_guidelines")
                .get()
                .await()

            val guidelines = snapshot.documents.map { document ->
                StrategicGuideline(
                    id = document.id,
                    title = document.getString("title") ?: "",
                    description = document.getString("description") ?: ""
                )
            }

            Result.success(guidelines)
        } catch (exception: Exception) {
            Result.failure(exception)
        }
    }
}