package com.fiap.inovagab.repository

import com.fiap.inovagab.model.Project
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class ProjectRepository {

    private val firestore = FirebaseFirestore.getInstance()

    suspend fun createProject(project: Project): Result<Unit> {
        return try {

            firestore
                .collection("projects")
                .add(project)
                .await()

            Result.success(Unit)

        } catch (exception: Exception) {

            Result.failure(exception)
        }
    }

    suspend fun getAllProjects(): Result<List<Project>> {

        return try {

            val snapshot = firestore
                .collection("projects")
                .get()
                .await()

            val projects = snapshot.documents.map { document ->

                Project(
                    id = document.id,
                    name = document.getString("name") ?: "",
                    responsible = document.getString("responsible") ?: "",
                    status = document.getString("status") ?: "EM_ANDAMENTO",
                    progress = (document.getLong("progress") ?: 0).toInt(),
                    investment = document.getDouble("investment") ?: 0.0,
                    expectedReturn = document.getDouble("expectedReturn") ?: 0.0
                )
            }

            Result.success(projects)

        } catch (exception: Exception) {

            Result.failure(exception)
        }
    }
    suspend fun updateProjectProgress(
        projectId: String,
        progress: Int
    ): Result<Unit> {
        return try {
            firestore
                .collection("projects")
                .document(projectId)
                .update("progress", progress)
                .await()

            Result.success(Unit)
        } catch (exception: Exception) {
            Result.failure(exception)
        }
    }
}