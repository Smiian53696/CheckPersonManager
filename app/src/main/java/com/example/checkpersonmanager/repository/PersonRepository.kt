package com.example.checkpersonmanager.repository

import com.example.checkpersonmanager.data.DatabaseHelper
import com.example.checkpersonmanager.model.Person

class PersonRepository(private val database: DatabaseHelper) {

    fun addPerson(person: Person): Long {
        return database.addPerson(person) // dodawanie osoby
    }

    fun getAllPersons(): List<Person> {
        return database.getAllPersons() // pobieranie osób
    }

    fun deletePerson(id: Int): Int {
        return database.deletePerson(id) // usuwanie osoby
    }
}