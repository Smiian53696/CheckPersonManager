package com.example.checkpersonmanager.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.checkpersonmanager.model.Person

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "persons.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE persons (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                firstName TEXT NOT NULL,
                lastName TEXT NOT NULL,
                birthDate TEXT NOT NULL,
                phone TEXT NOT NULL,
                email TEXT NOT NULL,
                address TEXT NOT NULL
            )
            """.trimIndent()
        ) // tworzenie tabeli
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        db.execSQL("DROP TABLE IF EXISTS persons")
        onCreate(db)
    }

    fun addPerson(person: Person): Long {

        val db = writableDatabase

        val values = ContentValues().apply {
            put("firstName", person.firstName)
            put("lastName", person.lastName)
            put("birthDate", person.birthDate)
            put("phone", person.phone)
            put("email", person.email)
            put("address", person.address)
        }

        return db.insert("persons", null, values)
    }

    fun getAllPersons(): List<Person> {

        val persons = mutableListOf<Person>()
        val db = readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM persons ORDER BY id ASC", null
        )

        cursor.use {
            while (it.moveToNext()) {

                val person = Person(
                    id = it.getInt(
                        it.getColumnIndexOrThrow("id")
                    ),
                    firstName = it.getString(
                        it.getColumnIndexOrThrow("firstName")
                    ),
                    lastName = it.getString(
                        it.getColumnIndexOrThrow("lastName")
                    ),
                    birthDate = it.getString(
                        it.getColumnIndexOrThrow("birthDate")
                    ),
                    phone = it.getString(
                        it.getColumnIndexOrThrow("phone")
                    ),
                    email = it.getString(
                        it.getColumnIndexOrThrow("email")
                    ),
                    address = it.getString(
                        it.getColumnIndexOrThrow("address")
                    )
                )

                persons.add(person)
            }
        }

        return persons
    }

    fun updatePerson(person: Person): Int {

        val db = writableDatabase

        val values = ContentValues().apply {
            put("firstName", person.firstName)
            put("lastName", person.lastName)
            put("birthDate", person.birthDate)
            put("phone", person.phone)
            put("email", person.email)
            put("address", person.address)
        }

        return db.update(
            "persons",
            values,
            "id = ?",
            arrayOf(person.id.toString())
        ) // aktualizacja danych osoby
    }

    fun deletePerson(id: Int): Int {

        val db = writableDatabase

        return db.delete(
            "persons",
            "id = ?",
            arrayOf(id.toString())
        ) // usuwanie osoby
    }
}