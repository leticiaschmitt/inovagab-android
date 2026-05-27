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
fun ManagerHomeScreen(
    user: User,
    onEvaluateIdeas: () -> Unit,
    onCreateProject: () -> Unit,
    onProjects: () -> Unit,
    onGuidelines: () -> Unit,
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
            text = "Painel do Gestor",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(text = "Olá, ${user.name}")
        Text(text = "Pontos de curadoria: ${user.points}")

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onEvaluateIdeas) {
            Text("Avaliar ideias")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = { }) {
            Text("Priorizar ideias")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = onCreateProject) {
            Text("Cadastrar projeto")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = onProjects) {
            Text("Acompanhar projetos")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = onGuidelines) {
            Text("Orientações estratégicas")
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