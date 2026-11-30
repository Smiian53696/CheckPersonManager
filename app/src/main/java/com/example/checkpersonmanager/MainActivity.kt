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
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val viewModel =
            ViewModelProvider(this)[PersonViewModel::class.java]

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

    var selectedPersonId by rememberSaveable {
        mutableStateOf<Int?>(null)
    }

    var hasChanges by rememberSaveable {
        mutableStateOf(false)
    }

    var showExitDialog by rememberSaveable {
        mutableStateOf(false)
    }

    val persons by viewModel.persons

    val selectedPerson = persons.find {
        it.id == selectedPersonId
    }

    val snackbarHostState = remember {
        SnackbarHostState()
    }

    val scope = rememberCoroutineScope()

    fun showMessage(message: String) {
        scope.launch {
            snackbarHostState.showSnackbar(message)
        }
    }

    fun goBack() {

        currentScreen = if (currentScreen == "editForm") {
            "edit"
        } else {
            "home"
        }

        selectedPersonId = null
        hasChanges = false
        showExitDialog = false
    }

    fun requestBack() {

        if (hasChanges &&
            (currentScreen == "add" ||
                    currentScreen == "editForm")
        ) {
            showExitDialog = true
        } else {
            goBack()
        }
    }

    val screenTitle = when (currentScreen) {

        "add" -> "Dodaj osobę"
        "list" -> "Lista osób"
        "edit" -> "Wybierz osobę"
        "editForm" -> "Edytuj osobę"
        "delete" -> "Usuń osobę"
        else -> "CheckPersonManager"
    }

    BackHandler(enabled = currentScreen != "home") {
        requestBack()
    }

    Scaffold(

        modifier = Modifier.fillMaxSize(),

        snackbarHost = {
            SnackbarHost(snackbarHostState)
        },

        topBar = {

            TopAppBar(

                title = {
                    Text(screenTitle)
                },

                navigationIcon = {

                    if (currentScreen != "home") {

                        TextButton(
                            onClick = { requestBack() }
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
                            currentScreen = "edit"
                        },
                        icon = { Text("✎") },
                        label = { Text("Edytuj") }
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

                    onEditClick = {
                        currentScreen = "edit"
                    },

                    onDeleteClick = {
                        currentScreen = "delete"
                    }
                )

                "add" -> AddPersonScreen(

                    onDirtyChange = {
                        hasChanges = it
                    },

                    onSave = { person ->

                        val error = viewModel.savePerson(person)

                        if (error == null) {

                            hasChanges = false
                            currentScreen = "list"

                            showMessage(
                                "Osoba została dodana"
                            )
                        }

                        error
                    }
                )

                "list" -> PersonListScreen(

                    persons = persons,

                    onEdit = { person ->

                        selectedPersonId = person.id
                        currentScreen = "editForm"
                    }
                )

                "edit" -> PersonListScreen(

                    persons = persons,

                    onEdit = { person ->

                        selectedPersonId = person.id
                        currentScreen = "editForm"
                    }
                )

                "editForm" -> {

                    if (selectedPerson != null) {

                        AddPersonScreen(

                            person = selectedPerson,

                            onDirtyChange = {
                                hasChanges = it
                            },

                            onSave = { person ->

                                val error =
                                    viewModel.savePerson(person)

                                if (error == null) {

                                    hasChanges = false
                                    selectedPersonId = null
                                    currentScreen = "list"

                                    showMessage(
                                        "Dane zostały zaktualizowane"
                                    )
                                }

                                error
                            }
                        )

                    } else {

                        Text(
                            text = "Nie znaleziono osoby",
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }

                "delete" -> DeletePersonScreen(

                    persons = persons,

                    onDelete = { id ->

                        val success = viewModel.deletePerson(id)

                        if (success) {

                            showMessage(
                                "Osoba została usunięta"
                            )
                        }

                        success
                    }
                )
            }
        }
    }

    if (showExitDialog) {

        AlertDialog(

            onDismissRequest = {
                showExitDialog = false
            },

            title = {
                Text("Niezapisane zmiany")
            },

            text = {
                Text(
                    "Czy na pewno chcesz wyjść bez zapisania zmian?"
                )
            },

            confirmButton = {

                TextButton(
                    onClick = { goBack() }
                ) {
                    Text("Wyjdź")
                }
            },

            dismissButton = {

                TextButton(
                    onClick = {
                        showExitDialog = false
                    }
                ) {
                    Text("Anuluj")
                }
            }
        )
    }
}