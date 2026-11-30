package com.example.checkpersonmanager.model

data class Person(
    val id: Int = 0, // identyfikator osoby
    val firstName: String, // imię
    val lastName: String, // nazwisko
    val birthDate: String, // data urodzenia
    val phone: String, // numer telefonu
    val email: String, // adres email
    val address: String // adres zamieszkania
)