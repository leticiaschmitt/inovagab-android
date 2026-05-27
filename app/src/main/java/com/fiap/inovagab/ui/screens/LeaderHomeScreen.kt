package com.fiap.inovagab.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.fiap.inovagab.model.User
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

@Composable
fun LeaderHomeScreen(
    user: User,
    onGuidelines: () -> Unit,
    onDashboard: () -> Unit,
    onProjects: () -> Unit,
    onRanking: () -> Unit,
    onLogout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Painel da Liderança",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(text = "Olá, ${user.name}")
        Text(text = "Pontos estratégicos: ${user.points}")

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onGuidelines) {
            Text("Gerenciar orientações")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = onProjects) {
            Text("Consultar projetos")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = onDashboard) {
            Text("Dashboard de resultados")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = onRanking) {
            Text("Ranking de inovação")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onLogout) {
            Text("Sair")
        }
    }
}