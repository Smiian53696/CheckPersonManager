package com.example.checkpersonmanager.viewmodel

import android.app.Application
import android.database.sqlite.SQLiteException
import androidx.lifecycle.AndroidViewModel
import androidx.compose.runtime.mutableStateOf
import com.example.checkpersonmanager.data.DatabaseHelper
import com.example.checkpersonmanager.model.Person
import com.example.checkpersonmanager.model.PersonValidator
import com.example.checkpersonmanager.repository.PersonRepository

class PersonViewModel(application: Application) :
    AndroidViewModel(application) {

    private val database = DatabaseHelper(application)
    private val repository = PersonRepository(database)

    var persons = mutableStateOf<List<Person>>(emptyList())
        private set

    init {
        loadPersons()
    }

    fun loadPersons() {
        persons.value = repository.getAllPersons()
    }

    fun isDuplicate(person: Person): Boolean {

        return persons.value.any { existing ->

            existing.id != person.id &&
                    existing.firstName.equals(
                        person.firstName, ignoreCase = true
                    ) &&
                    existing.lastName.equals(
                        person.lastName, ignoreCase = true
                    ) &&
                    existing.birthDate == person.birthDate &&
                    existing.phone.filter { it.isDigit() } ==
                    person.phone.filter { it.isDigit() } &&
                    existing.email.equals(
                        person.email, ignoreCase = true
                    ) &&
                    existing.address.equals(
                        person.address, ignoreCase = true
                    )
        }
    }

    fun savePerson(person: Person): String? {

        val error = PersonValidator.validate(person)

        if (error != null) {
            return error
        }

        if (isDuplicate(person)) {
            return "Taka osoba już istnieje w bazie"
        }

        return try {

            val success = if (person.id == 0) {
                repository.addPerson(person) != -1L
            } else {
                repository.updatePerson(person) > 0
            }

            if (success) {
                loadPersons()
                null
            } else {
                "Nie udało się zapisać danych"
            }

        } catch (e: SQLiteException) {
            "Błąd podczas zapisywania danych"
        }
    }

    fun deletePerson(id: Int): Boolean {

        return try {
            val result = repository.deletePerson(id)

            if (result > 0) {
                loadPersons()
                true
            } else {
                false
            }

        } catch (e: SQLiteException) {
            false
        }
    }

    override fun onCleared() {
        database.close()
        super.onCleared()
    }
}