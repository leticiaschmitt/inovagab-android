package com.fiap.inovagab.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fiap.inovagab.model.User
import com.fiap.inovagab.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RankingViewModel : ViewModel() {

    private val repository = UserRepository()

    private val _ranking = MutableStateFlow<List<User>>(emptyList())
    val ranking: StateFlow<List<User>> = _ranking

    fun loadRanking() {
        viewModelScope.launch {
            val result = repository.getRanking()

            result.onSuccess {
                _ranking.value = it
            }
        }
    }
}