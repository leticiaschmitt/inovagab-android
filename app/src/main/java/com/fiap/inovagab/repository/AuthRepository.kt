package com.fiap.inovagab.repository

import com.fiap.inovagab.model.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class AuthRepository {

    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()

    suspend fun login(email: String, password: String): Result<User> {
        return try {
            auth.signInWithEmailAndPassword(email, password).await()

            val querySnapshot = firestore.collection("users")
                .whereEqualTo("email", email)
                .get()
                .await()

            val document = querySnapshot.documents.firstOrNull()

            if (document != null) {
                val user = User(
                    id = document.id,
                    name = document.getString("name") ?: "",
                    email = document.getString("email") ?: "",
                    role = document.getString("role") ?: "",
                    points = document.getLong("points") ?: 0
                )

                Result.success(user)
            } else {
                Result.failure(Exception("Usuário autenticado, mas perfil não encontrado no Firestore."))
            }
        } catch (exception: Exception) {
            Result.failure(exception)
        }
    }

    fun logout() {
        auth.signOut()
    }
}