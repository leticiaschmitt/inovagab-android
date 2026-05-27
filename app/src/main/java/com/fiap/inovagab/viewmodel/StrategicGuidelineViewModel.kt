package com.fiap.inovagab.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fiap.inovagab.model.StrategicGuideline
import com.fiap.inovagab.repository.StrategicGuidelineRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class StrategicGuidelineViewModel : ViewModel() {

    private val repository = StrategicGuidelineRepository()

    private val _guidelines = MutableStateFlow<List<StrategicGuideline>>(emptyList())
    val guidelines: StateFlow<List<StrategicGuideline>> = _guidelines

    private val _successMessage = MutableStateFlow<String?>(null)
    val successMessage: StateFlow<String?> = _successMessage

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    fun createGuideline(guideline: StrategicGuideline) {
        viewModelScope.launch {
            val result = repository.createGuideline(guideline)

            result.onSuccess {
                _successMessage.value = "Orientação cadastrada com sucesso!"
                _errorMessage.value = null
                loadGuidelines()
            }

            result.onFailure {
                _errorMessage.value = "Erro ao cadastrar orientação."
                _successMessage.value = null
            }
        }
    }

    fun loadGuidelines() {
        viewModelScope.launch {
            val result = repository.getGuidelines()

            result.onSuccess {
                _guidelines.value = it
                _errorMessage.value = null
            }

            result.onFailure {
                _errorMessage.value = "Erro ao carregar orientações."
            }
        }
    }
}