package com.fiap.inovagab.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fiap.inovagab.model.Project
import com.fiap.inovagab.viewmodel.ProjectViewModel

@Composable
fun CreateProjectScreen(
    onBack: () -> Unit,
    projectViewModel: ProjectViewModel = viewModel()
) {
    var name by remember { mutableStateOf("") }
    var responsible by remember { mutableStateOf("") }
    var investment by remember { mutableStateOf("") }
    var expectedReturn by remember { mutableStateOf("") }

    val successMessage by projectViewModel.successMessage.collectAsState()
    val errorMessage by projectViewModel.errorMessage.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Cadastrar Projeto",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Nome do projeto") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = responsible,
            onValueChange = { responsible = it },
            label = { Text("Responsável") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = investment,
            onValueChange = { investment = it },
            label = { Text("Investimento previsto") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = expectedReturn,
            onValueChange = { expectedReturn = it },
            label = { Text("Retorno esperado") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                val project = Project(
                    name = name,
                    responsible = responsible,
                    investment = investment.toDoubleOrNull() ?: 0.0,
                    expectedReturn = expectedReturn.toDoubleOrNull() ?: 0.0
                )

                projectViewModel.createProject(project)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Salvar projeto")
        }

        successMessage?.let {
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = it, color = MaterialTheme.colorScheme.primary)
        }

        errorMessage?.let {
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = it, color = MaterialTheme.colorScheme.error)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Voltar")
        }
    }
}