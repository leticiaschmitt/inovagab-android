package com.fiap.inovagab.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fiap.inovagab.model.Project
import com.fiap.inovagab.repository.ProjectRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProjectViewModel : ViewModel() {

    private val repository = ProjectRepository()

    private val _projects = MutableStateFlow<List<Project>>(emptyList())
    val projects: StateFlow<List<Project>> = _projects

    private val _successMessage = MutableStateFlow<String?>(null)
    val successMessage: StateFlow<String?> = _successMessage

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    fun createProject(project: Project) {
        viewModelScope.launch {
            val result = repository.createProject(project)

            result.onSuccess {
                _successMessage.value = "Projeto cadastrado com sucesso!"
                _errorMessage.value = null
            }

            result.onFailure {
                _errorMessage.value = "Erro ao cadastrar projeto."
                _successMessage.value = null
            }
        }
    }

    fun loadProjects() {
        viewModelScope.launch {
            val result = repository.getAllProjects()

            result.onSuccess {
                _projects.value = it
                _errorMessage.value = null
            }

            result.onFailure {
                _errorMessage.value = "Erro ao carregar projetos."
            }
        }
    }
    fun updateProjectProgress(
        projectId: String,
        progress: Int
    ) {
        viewModelScope.launch {
            val result = repository.updateProjectProgress(projectId, progress)

            result.onSuccess {
                _successMessage.value = "Progresso atualizado com sucesso!"
                _errorMessage.value = null
                loadProjects()
            }

            result.onFailure {
                _errorMessage.value = "Erro ao atualizar progresso."
                _successMessage.value = null
            }
        }
    }
}