package com.example.checkpersonmanager.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.compose.runtime.mutableStateOf
import com.example.checkpersonmanager.data.DatabaseHelper
import com.example.checkpersonmanager.model.Person
import com.example.checkpersonmanager.repository.PersonRepository

class PersonViewModel(application: Application) :
    AndroidViewModel(application) {

    private val database = DatabaseHelper(application)
    private val repository = PersonRepository(database)

    var persons = mutableStateOf<List<Person>>(emptyList())
        private set

    init {
        loadPersons() // pobieranie danych przy uruchomieniu
    }

    fun loadPersons() {
        persons.value = repository.getAllPersons()
    }

    fun addPerson(person: Person): Boolean {
        val result = repository.addPerson(person)

        if (result != -1L) {
            loadPersons() // odświeżanie listy
            return true
        }

        return false
    }

    fun deletePerson(id: Int): Boolean {
        val result = repository.deletePerson(id)

        if (result > 0) {
            loadPersons() // odświeżanie listy
            return true
        }

        return false
    }

    override fun onCleared() {
        database.close() // zamykanie bazy danych
        super.onCleared()
    }
}