package com.fiap.inovagab.repository

import com.fiap.inovagab.model.User
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class UserRepository {

    private val firestore = FirebaseFirestore.getInstance()

    suspend fun getRanking(): Result<List<User>> {
        return try {
            val snapshot = firestore
                .collection("users")
                .get()
                .await()

            val users = snapshot.documents.map { document ->
                User(
                    id = document.id,
                    name = document.getString("name") ?: "",
                    email = document.getString("email") ?: "",
                    role = document.getString("role") ?: "",
                    points = document.getLong("points") ?: 0
                )
            }.sortedByDescending { it.points }

            Result.success(users)
        } catch (exception: Exception) {
            Result.failure(exception)
        }
    }
}