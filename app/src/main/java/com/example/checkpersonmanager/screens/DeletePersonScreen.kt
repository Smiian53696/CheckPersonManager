package com.example.checkpersonmanager.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.checkpersonmanager.model.Person

@Composable
fun DeletePersonScreen(
    persons: List<Person>,
    onDelete: (Int) -> Boolean
) {
    var selectedPerson by remember { mutableStateOf<Person?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Wybierz osobę do usunięcia",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        error?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error
            )
        }

        if (persons.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Brak osób do usunięcia")
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(persons, key = { it.id }) { person ->

                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = "${person.firstName} ${person.lastName}",
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = person.email,
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }

                            Button(
                                onClick = {
                                    selectedPerson = person
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.error,
                                    contentColor = MaterialTheme.colorScheme.onError
                                )
                            ) {
                                Text("Usuń")
                            }
                        }
                    }
                }
            }
        }
    }

    selectedPerson?.let { person ->

        AlertDialog(
            onDismissRequest = {
                selectedPerson = null
            },
            title = {
                Text("Potwierdzenie")
            },
            text = {
                Text(
                    "Czy na pewno chcesz usunąć osobę " +
                            "${person.firstName} ${person.lastName}?"
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        error = if (onDelete(person.id)) {
                            null
                        } else {
                            "Nie udało się usunąć osoby"
                        }

                        selectedPerson = null
                    }
                ) {
                    Text("Usuń")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        selectedPerson = null
                    }
                ) {
                    Text("Anuluj")
                }
            }
        )
    }
}