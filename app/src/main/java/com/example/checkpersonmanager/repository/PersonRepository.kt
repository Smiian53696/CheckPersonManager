package com.example.checkpersonmanager.repository

import com.example.checkpersonmanager.data.DatabaseHelper
import com.example.checkpersonmanager.model.Person

class PersonRepository(private val database: DatabaseHelper) {

    fun addPerson(person: Person): Long {
        return database.addPerson(person)
    }

    fun getAllPersons(): List<Person> {
        return database.getAllPersons()
    }

    fun updatePerson(person: Person): Int {
        return database.updatePerson(person)
    }

    fun deletePerson(id: Int): Int {
        return database.deletePerson(id)
    }
}