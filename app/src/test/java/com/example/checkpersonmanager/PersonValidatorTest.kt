package com.example.checkpersonmanager

import com.example.checkpersonmanager.model.Person
import com.example.checkpersonmanager.model.PersonValidator
import org.junit.Assert.*
import org.junit.Test

class PersonValidatorTest {

    private val person = Person(
        firstName = "Jan",
        lastName = "Kowalski",
        birthDate = "15.05.2002",
        phone = "500123456",
        email = "jan@example.com",
        address = "ul. Testowa 10"
    )

    @Test
    fun correctPerson() {
        assertNull(PersonValidator.validate(person))
    }

    @Test
    fun emptyFirstName() {
        assertNotNull(
            PersonValidator.validate(
                person.copy(firstName = "")
            )
        )
    }

    @Test
    fun emptyLastName() {
        assertNotNull(
            PersonValidator.validate(
                person.copy(lastName = "")
            )
        )
    }

    @Test
    fun nameWithNumbers() {
        assertFalse(
            PersonValidator.isValidName("Jan123")
        )
    }

    @Test
    fun polishName() {
        assertTrue(
            PersonValidator.isValidName("Łukasz")
        )
    }

    @Test
    fun doubleName() {
        assertTrue(
            PersonValidator.isValidName("Anna-Maria")
        )
    }

    @Test
    fun longName() {
        assertFalse(
            PersonValidator.isValidName("a".repeat(81))
        )
    }

    @Test
    fun correctDate() {
        assertTrue(
            PersonValidator.isValidDate("15.05.2002")
        )
    }

    @Test
    fun incorrectDate() {
        assertFalse(
            PersonValidator.isValidDate("31.02.2000")
        )
    }

    @Test
    fun futureDate() {
        assertFalse(
            PersonValidator.isValidDate("01.01.2999")
        )
    }

    @Test
    fun leapYear() {
        assertTrue(
            PersonValidator.isValidDate("29.02.2000")
        )
    }

    @Test
    fun incorrectLeapYear() {
        assertFalse(
            PersonValidator.isValidDate("29.02.2001")
        )
    }

    @Test
    fun correctPhone() {
        assertTrue(
            PersonValidator.isValidPhone("+48 500 123 456")
        )
    }

    @Test
    fun shortPhone() {
        assertFalse(
            PersonValidator.isValidPhone("123")
        )
    }

    @Test
    fun phoneWithLetters() {
        assertFalse(
            PersonValidator.isValidPhone("500abc456")
        )
    }

    @Test
    fun correctEmail() {
        assertTrue(
            PersonValidator.isValidEmail("jan@example.com")
        )
    }

    @Test
    fun incorrectEmail() {
        assertFalse(
            PersonValidator.isValidEmail("janexample.com")
        )
    }

    @Test
    fun incorrectEmailWithDots() {
        assertFalse(
            PersonValidator.isValidEmail("jan..test@example.com")
        )
    }

    @Test
    fun emptyAddress() {
        assertNotNull(
            PersonValidator.validate(
                person.copy(address = "")
            )
        )
    }

    @Test
    fun longAddress() {
        assertNotNull(
            PersonValidator.validate(
                person.copy(address = "a".repeat(251))
            )
        )
    }
}