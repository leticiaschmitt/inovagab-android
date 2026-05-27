package com.fiap.inovagab.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class DashboardViewModel : ViewModel() {

    private val firestore = FirebaseFirestore.getInstance()

    private val _totalIdeas = MutableStateFlow(0)
    val totalIdeas: StateFlow<Int> = _totalIdeas

    private val _approvedIdeas = MutableStateFlow(0)
    val approvedIdeas: StateFlow<Int> = _approvedIdeas

    private val _rejectedIdeas = MutableStateFlow(0)
    val rejectedIdeas: StateFlow<Int> = _rejectedIdeas

    private val _estimatedROI = MutableStateFlow(0)
    val estimatedROI: StateFlow<Int> = _estimatedROI

    private val _productivityGain = MutableStateFlow(0)
    val productivityGain: StateFlow<Int> = _productivityGain

    fun loadDashboard() {

        viewModelScope.launch {

            val snapshot = firestore
                .collection("ideas")
                .get()
                .await()

            val ideas = snapshot.documents

            val approved =
                ideas.count {
                    it.getString("status") == "APROVADA"
                }

            val rejected =
                ideas.count {
                    it.getString("status") == "REJEITADA"
                }

            _totalIdeas.value = ideas.size
            _approvedIdeas.value = approved
            _rejectedIdeas.value = rejected

            _estimatedROI.value = approved * 5000
            _productivityGain.value = approved * 12
        }
    }
}