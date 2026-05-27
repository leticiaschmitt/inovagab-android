package com.fiap.inovagab.repository

import com.fiap.inovagab.model.Idea
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class IdeaRepository {

    private val firestore = FirebaseFirestore.getInstance()

    suspend fun createIdea(idea: Idea): Result<Unit> {
        return try {
            firestore
                .collection("ideas")
                .add(idea)
                .await()

            Result.success(Unit)
        } catch (exception: Exception) {
            Result.failure(exception)
        }
    }

    suspend fun getIdeasByUser(email: String): Result<List<Idea>> {
        return try {
            val snapshot = firestore
                .collection("ideas")
                .whereEqualTo("createdBy", email)
                .get()
                .await()

            val ideas = snapshot.documents.map { document ->
                Idea(
                    id = document.id,
                    title = document.getString("title") ?: "",
                    description = document.getString("description") ?: "",
                    createdBy = document.getString("createdBy") ?: "",
                    status = document.getString("status") ?: "PENDENTE",
                    priority = (document.getLong("priority") ?: 0).toInt()
                )
            }

            Result.success(ideas)
        } catch (exception: Exception) {
            Result.failure(exception)
        }
    }

    suspend fun getAllIdeas(): Result<List<Idea>> {
        return try {
            val snapshot = firestore
                .collection("ideas")
                .get()
                .await()

            val ideas = snapshot.documents.map { document ->
                Idea(
                    id = document.id,
                    title = document.getString("title") ?: "",
                    description = document.getString("description") ?: "",
                    createdBy = document.getString("createdBy") ?: "",
                    status = document.getString("status") ?: "PENDENTE",
                    priority = (document.getLong("priority") ?: 0).toInt()
                )
            }

            Result.success(ideas)
        } catch (exception: Exception) {
            Result.failure(exception)
        }
    }

    suspend fun updateIdeaStatus(
        ideaId: String,
        newStatus: String
    ): Result<Unit> {
        return try {
            firestore
                .collection("ideas")
                .document(ideaId)
                .update("status", newStatus)
                .await()

            Result.success(Unit)
        } catch (exception: Exception) {
            Result.failure(exception)
        }
    }

    suspend fun updateIdeaPriority(
        ideaId: String,
        priority: Int
    ): Result<Unit> {
        return try {
            firestore
                .collection("ideas")
                .document(ideaId)
                .update("priority", priority)
                .await()

            Result.success(Unit)
        } catch (exception: Exception) {
            Result.failure(exception)
        }
    }
}