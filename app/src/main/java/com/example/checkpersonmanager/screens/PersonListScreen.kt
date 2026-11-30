package com.example.checkpersonmanager.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.checkpersonmanager.model.Person
import java.text.Collator
import java.util.Locale

@Composable
fun PersonListScreen(
    persons: List<Person>,
    onEdit: ((Person) -> Unit)? = null
) {

    var search by rememberSaveable {
        mutableStateOf("")
    }

    var ascending by rememberSaveable {
        mutableStateOf(true)
    }

    val filteredPersons = remember(persons, search, ascending) {

        val collator = Collator.getInstance(
            Locale("pl", "PL")
        )

        val query = search.trim()

        val filtered = persons.filter { person ->

            "${person.firstName} ${person.lastName}"
                .contains(query, ignoreCase = true) ||

                    person.phone.contains(
                        query, ignoreCase = true
                    ) ||

                    person.email.contains(
                        query, ignoreCase = true
                    )
        }

        val sorted = filtered.sortedWith { first, second ->

            val result = collator.compare(
                first.lastName,
                second.lastName
            )

            if (result == 0) {
                collator.compare(
                    first.firstName,
                    second.firstName
                )
            } else {
                result
            }
        }

        if (ascending) sorted else sorted.reversed()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            label = { Text("Szukaj osoby") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {
                if (search.isNotEmpty()) {
                    TextButton(
                        onClick = { search = "" }
                    ) {
                        Text("×")
                    }
                }
            }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text(
                "Liczba osób: ${filteredPersons.size}/${persons.size}"
            )

            OutlinedButton(
                onClick = {
                    ascending = !ascending
                }
            ) {
                Text(
                    if (ascending) "A-Z" else "Z-A"
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (filteredPersons.isEmpty()) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    if (persons.isEmpty()) {
                        "Brak zapisanych osób"
                    } else {
                        "Nie znaleziono osób"
                    }
                )
            }

        } else {

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                items(
                    filteredPersons,
                    key = { it.id }
                ) { person ->

                    PersonCard(
                        person = person,
                        onEdit = onEdit
                    )
                }
            }
        }
    }
}

@Composable
fun PersonCard(
    person: Person,
    onEdit: ((Person) -> Unit)? = null
) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {

            Text(
                text = "${person.firstName} ${person.lastName}",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            HorizontalDivider()

            Text("Data urodzenia: ${person.birthDate}")
            Text("Telefon: ${person.phone}")
            Text("E-mail: ${person.email}")
            Text("Adres: ${person.address}")

            if (onEdit != null) {

                OutlinedButton(
                    onClick = { onEdit(person) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Edytuj")
                }
            }
        }
    }
}