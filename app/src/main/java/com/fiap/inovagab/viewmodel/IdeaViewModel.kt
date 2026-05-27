package com.fiap.inovagab.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fiap.inovagab.model.Idea
import com.fiap.inovagab.repository.IdeaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class IdeaViewModel : ViewModel() {

    private val repository = IdeaRepository()

    private val _ideas = MutableStateFlow<List<Idea>>(emptyList())
    val ideas: StateFlow<List<Idea>> = _ideas

    private val _successMessage = MutableStateFlow<String?>(null)
    val successMessage: StateFlow<String?> = _successMessage

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    fun createIdea(idea: Idea) {
        viewModelScope.launch {
            val result = repository.createIdea(idea)

            result.onSuccess {
                _successMessage.value = "Ideia cadastrada com sucesso!"
                _errorMessage.value = null
            }

            result.onFailure {
                _errorMessage.value = "Erro ao cadastrar ideia."
                _successMessage.value = null
            }
        }
    }

    fun loadIdeasByUser(email: String) {
        viewModelScope.launch {
            val result = repository.getIdeasByUser(email)

            result.onSuccess { ideasList ->
                _ideas.value = ideasList
                _errorMessage.value = null
            }

            result.onFailure {
                _errorMessage.value = "Erro ao carregar ideias."
            }
        }
    }

    fun loadAllIdeas() {
        viewModelScope.launch {
            val result = repository.getAllIdeas()

            result.onSuccess { ideasList ->
                _ideas.value = ideasList
                _errorMessage.value = null
            }

            result.onFailure {
                _errorMessage.value = "Erro ao carregar ideias."
            }
        }
    }

    fun updateIdeaStatus(
        ideaId: String,
        newStatus: String
    ) {
        viewModelScope.launch {
            val result = repository.updateIdeaStatus(
                ideaId,
                newStatus
            )

            result.onSuccess {
                _successMessage.value = "Status atualizado com sucesso!"
                _errorMessage.value = null
                loadAllIdeas()
            }

            result.onFailure {
                _errorMessage.value = "Erro ao atualizar status."
                _successMessage.value = null
            }
        }
    }

    fun updateIdeaPriority(
        ideaId: String,
        priority: Int
    ) {
        viewModelScope.launch {
            val result = repository.updateIdeaPriority(ideaId, priority)

            result.onSuccess {
                _successMessage.value = "Prioridade atualizada com sucesso!"
                _errorMessage.value = null
                loadAllIdeas()
            }

            result.onFailure {
                _errorMessage.value = "Erro ao atualizar prioridade."
                _successMessage.value = null
            }
        }
    }
}