package com.example.checkpersonmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import com.example.checkpersonmanager.screens.*
import com.example.checkpersonmanager.ui.theme.CheckPersonManagerTheme
import com.example.checkpersonmanager.viewmodel.PersonViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val viewModel = ViewModelProvider(this)[PersonViewModel::class.java]

        setContent {
            CheckPersonManagerTheme {
                PersonApp(viewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonApp(viewModel: PersonViewModel) {

    var currentScreen by rememberSaveable {
        mutableStateOf("home")
    }

    val persons by viewModel.persons

    val screenTitle = when (currentScreen) {
        "add" -> "Dodaj osobę"
        "list" -> "Lista osób"
        "delete" -> "Usuń osobę"
        else -> "CheckPersonManager"
    }

    BackHandler(enabled = currentScreen != "home") {
        currentScreen = "home" // powrót do ekranu głównego
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),

        topBar = {
            TopAppBar(
                title = {
                    Text(screenTitle)
                },
                navigationIcon = {
                    if (currentScreen != "home") {
                        TextButton(
                            onClick = {
                                currentScreen = "home"
                            }
                        ) {
                            Text("← Wstecz")
                        }
                    }
                }
            )
        },

        bottomBar = {
            if (currentScreen == "home") {
                NavigationBar {

                    NavigationBarItem(
                        selected = false,
                        onClick = {
                            currentScreen = "add"
                        },
                        icon = { Text("+") },
                        label = { Text("Dodaj") }
                    )

                    NavigationBarItem(
                        selected = false,
                        onClick = {
                            currentScreen = "list"
                        },
                        icon = { Text("≡") },
                        label = { Text("Lista") }
                    )

                    NavigationBarItem(
                        selected = false,
                        onClick = {
                            currentScreen = "delete"
                        },
                        icon = { Text("−") },
                        label = { Text("Usuń") }
                    )
                }
            }
        }
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentScreen) {

                "home" -> HomeScreen(
                    onAddClick = {
                        currentScreen = "add"
                    },
                    onListClick = {
                        currentScreen = "list"
                    },
                    onDeleteClick = {
                        currentScreen = "delete"
                    }
                )

                "add" -> AddPersonScreen(
                    onSave = { person ->
                        val result = viewModel.addPerson(person)

                        if (result) {
                            currentScreen = "list"
                        }

                        result
                    }
                )

                "list" -> PersonListScreen(
                    persons = persons
                )

                "delete" -> DeletePersonScreen(
                    persons = persons,
                    onDelete = { id ->
                        viewModel.deletePerson(id)
                    }
                )
            }
        }
    }
}