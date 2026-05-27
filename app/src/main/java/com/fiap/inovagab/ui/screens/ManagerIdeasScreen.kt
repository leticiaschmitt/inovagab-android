package com.fiap.inovagab.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fiap.inovagab.viewmodel.IdeaViewModel

@Composable
fun ManagerIdeasScreen(
    onBack: () -> Unit,
    ideaViewModel: IdeaViewModel = viewModel()
) {

    val ideas by ideaViewModel.ideas.collectAsState()

    val successMessage by
    ideaViewModel.successMessage.collectAsState()

    val errorMessage by
    ideaViewModel.errorMessage.collectAsState()

    LaunchedEffect(Unit) {
        ideaViewModel.loadAllIdeas()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {

        Text(
            text = "Ideias para avaliação",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        successMessage?.let {

            Text(
                text = it,
                color = MaterialTheme.colorScheme.primary
            )
        }

        errorMessage?.let {

            Text(
                text = it,
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (ideas.isEmpty()) {

            Text("Nenhuma ideia cadastrada ainda.")

        } else {

            LazyColumn(
                verticalArrangement =
                    Arrangement.spacedBy(12.dp),

                modifier = Modifier.weight(1f)
            ) {

                items(ideas) { idea ->

                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            Text(
                                text = idea.title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(
                                modifier = Modifier.height(8.dp)
                            )

                            Text(text = idea.description)

                            Spacer(
                                modifier = Modifier.height(8.dp)
                            )

                            Text(
                                text = "Criado por: ${idea.createdBy}"
                            )

                            Text(
                                text = "Status: ${idea.status}"
                            )

                            Text(
                                text = "Prioridade: ${idea.priority}"
                            )

                            Spacer(
                                modifier = Modifier.height(12.dp)
                            )

                            Row(
                                horizontalArrangement =
                                    Arrangement.spacedBy(8.dp),

                                modifier = Modifier.fillMaxWidth()
                            ) {

                                Button(
                                    onClick = {

                                        ideaViewModel
                                            .updateIdeaStatus(
                                                idea.id,
                                                "APROVADA"
                                            )
                                    },

                                    modifier = Modifier.weight(1f)
                                ) {

                                    Text("Aprovar")
                                }

                                OutlinedButton(
                                    onClick = {

                                        ideaViewModel
                                            .updateIdeaStatus(
                                                idea.id,
                                                "REJEITADA"
                                            )
                                    },

                                    modifier = Modifier.weight(1f)
                                ) {

                                    Text("Rejeitar")
                                }
                            }

                            Spacer(
                                modifier = Modifier.height(8.dp)
                            )

                            Button(
                                onClick = {

                                    val newPriority =
                                        (idea.priority + 1)
                                            .coerceAtMost(5)

                                    ideaViewModel
                                        .updateIdeaPriority(
                                            idea.id,
                                            newPriority
                                        )
                                },

                                modifier = Modifier.fillMaxWidth()
                            ) {

                                Text("Aumentar prioridade")
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Voltar")
        }
    }
}