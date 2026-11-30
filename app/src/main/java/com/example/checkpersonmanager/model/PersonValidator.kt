package com.example.checkpersonmanager.model

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object PersonValidator {

    fun validate(person: Person): String? {

        if (person.firstName.isBlank()) {
            return "Podaj imię"
        }

        if (person.lastName.isBlank()) {
            return "Podaj nazwisko"
        }

        if (!isValidDate(person.birthDate)) {
            return "Podaj poprawną datę urodzenia"
        }

        if (!isValidPhone(person.phone)) {
            return "Podaj poprawny numer telefonu"
        }

        if (!isValidEmail(person.email)) {
            return "Podaj poprawny adres e-mail"
        }

        if (person.address.isBlank()) {
            return "Podaj adres"
        }

        return null // brak błędów
    }

    fun isValidDate(date: String): Boolean {
        if (!date.matches(Regex("[0-9]{2}\\.[0-9]{2}\\.[0-9]{4}"))) {
            return false
        }

        return try {
            val format = SimpleDateFormat("dd.MM.yyyy", Locale.ROOT)
            format.isLenient = false

            val parsedDate = format.parse(date)

            parsedDate != null && !parsedDate.after(Date())
        } catch (e: Exception) {
            false
        }
    }

    fun isValidPhone(phone: String): Boolean {
        val digits = phone.count { it in '0'..'9' }

        return phone.matches(Regex("\\+?[0-9 ()-]+")) &&
                digits in 7..15
    }

    fun isValidEmail(email: String): Boolean {
        return email.matches(
            Regex("^[A-Za-z0-9._%+\\-]+@[A-Za-z0-9\\-]+(\\.[A-Za-z0-9\\-]+)+$")
        )
    }
}