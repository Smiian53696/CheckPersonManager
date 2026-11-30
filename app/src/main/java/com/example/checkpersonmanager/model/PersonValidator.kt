package com.example.checkpersonmanager.model

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object PersonValidator {

    fun validate(person: Person): String? {

        if (!isValidName(person.firstName)) {
            return "Podaj poprawne imię"
        }

        if (!isValidName(person.lastName)) {
            return "Podaj poprawne nazwisko"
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

        if (person.address.length > 250) {
            return "Adres jest za długi"
        }

        return null // brak błędów
    }

    fun isValidName(name: String): Boolean {
        return name.length in 1..80 &&
                name.matches(
                    Regex("\\p{L}[\\p{L}\\p{M}]*(?:[ '’\\-]\\p{L}[\\p{L}\\p{M}]*)*")
                )
    }

    fun isValidDate(date: String): Boolean {

        if (!date.matches(
                Regex("[0-9]{2}\\.[0-9]{2}\\.[0-9]{4}")
            )
        ) {
            return false
        }

        return try {
            val format = SimpleDateFormat(
                "dd.MM.yyyy",
                Locale.ROOT
            )

            format.isLenient = false

            val parsedDate = format.parse(date)

            parsedDate != null && !parsedDate.after(Date())

        } catch (e: Exception) {
            false
        }
    }

    fun isValidPhone(phone: String): Boolean {

        if (phone.length > 32) {
            return false
        }

        val digits = phone.count { it in '0'..'9' }

        return digits in 7..15 &&
                phone.matches(
                    Regex("\\+?[0-9]+(?:[ -][0-9]+)*")
                )
    }

    fun isValidEmail(email: String): Boolean {

        if (email.length > 254) {
            return false
        }

        val parts = email.split("@")

        if (parts.size != 2) {
            return false
        }

        val local = parts[0]
        val domain = parts[1]

        if (local.length !in 1..64) {
            return false
        }

        val localRegex =
            Regex("[A-Za-z0-9_%+\\-]+(?:\\.[A-Za-z0-9_%+\\-]+)*")

        val domainRegex =
            Regex("(?:[A-Za-z0-9](?:[A-Za-z0-9\\-]{0,61}[A-Za-z0-9])?\\.)+[A-Za-z]{2,63}")

        return local.matches(localRegex) &&
                domain.matches(domainRegex)
    }
}