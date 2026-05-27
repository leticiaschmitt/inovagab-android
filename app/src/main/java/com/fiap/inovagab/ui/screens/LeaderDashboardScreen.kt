package com.fiap.inovagab.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fiap.inovagab.viewmodel.DashboardViewModel

@Composable
fun LeaderDashboardScreen(
    onBack: () -> Unit,
    dashboardViewModel: DashboardViewModel = viewModel()
) {

    val totalIdeas by dashboardViewModel.totalIdeas.collectAsState()
    val approvedIdeas by dashboardViewModel.approvedIdeas.collectAsState()
    val rejectedIdeas by dashboardViewModel.rejectedIdeas.collectAsState()
    val estimatedROI by dashboardViewModel.estimatedROI.collectAsState()
    val productivityGain by dashboardViewModel.productivityGain.collectAsState()

    LaunchedEffect(Unit) {
        dashboardViewModel.loadDashboard()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Dashboard Estratégico",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        DashboardCard(
            title = "Total de Ideias",
            value = totalIdeas.toString()
        )

        DashboardCard(
            title = "Ideias Aprovadas",
            value = approvedIdeas.toString()
        )

        DashboardCard(
            title = "Ideias Rejeitadas",
            value = rejectedIdeas.toString()
        )

        DashboardCard(
            title = "ROI Estimado",
            value = "R$ $estimatedROI"
        )

        DashboardCard(
            title = "Ganho de Produtividade",
            value = "$productivityGain%"
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Voltar")
        }
    }
}

@Composable
fun DashboardCard(
    title: String,
    value: String
) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {

        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
        }
    }
}