package com.example.checkpersonmanager.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.checkpersonmanager.model.Person

@Composable
fun AddPersonScreen(
    person: Person? = null,
    onDirtyChange: (Boolean) -> Unit,
    onSave: (Person) -> String?
) {

    var firstName by rememberSaveable(person?.id) {
        mutableStateOf(person?.firstName ?: "")
    }

    var lastName by rememberSaveable(person?.id) {
        mutableStateOf(person?.lastName ?: "")
    }

    var birthDate by rememberSaveable(person?.id) {
        mutableStateOf(person?.birthDate ?: "")
    }

    var phone by rememberSaveable(person?.id) {
        mutableStateOf(person?.phone ?: "")
    }

    var email by rememberSaveable(person?.id) {
        mutableStateOf(person?.email ?: "")
    }

    var address by rememberSaveable(person?.id) {
        mutableStateOf(person?.address ?: "")
    }

    var error by rememberSaveable {
        mutableStateOf<String?>(null)
    }

    val hasChanges =
        firstName != (person?.firstName ?: "") ||
                lastName != (person?.lastName ?: "") ||
                birthDate != (person?.birthDate ?: "") ||
                phone != (person?.phone ?: "") ||
                email != (person?.email ?: "") ||
                address != (person?.address ?: "")

    SideEffect {
        onDirtyChange(hasChanges)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = if (person == null) {
                "Wprowadź dane osoby"
            } else {
                "Edytuj dane osoby"
            },
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = firstName,
            onValueChange = { firstName = it },
            label = { Text("Imię") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = lastName,
            onValueChange = { lastName = it },
            label = { Text("Nazwisko") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = birthDate,
            onValueChange = { birthDate = it },
            label = { Text("Data urodzenia") },
            placeholder = { Text("DD.MM.RRRR") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Numer telefonu") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Phone
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("E-mail") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = address,
            onValueChange = { address = it },
            label = { Text("Adres") },
            modifier = Modifier.fillMaxWidth()
        )

        error?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error
            )
        }

        Button(
            onClick = {

                val updatedPerson = Person(
                    id = person?.id ?: 0,
                    firstName = firstName.trim(),
                    lastName = lastName.trim(),
                    birthDate = birthDate.trim(),
                    phone = phone.trim(),
                    email = email.trim(),
                    address = address.trim()
                )

                error = onSave(updatedPerson)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (person == null) {
                    "Zapisz"
                } else {
                    "Zapisz zmiany"
                }
            )
        }
    }
}