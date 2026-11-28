package com.example.coffeeselector

import com.example.coffeeselector.data.model.NameDataClass
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NameUnitTest {

    private fun makeValidName(
        first: String = "Valid",
        last: String = "Name"
    ): NameDataClass {
        return NameDataClass(
            first = first,
            last = last
        )
    }

    //start of first name tests

    @Test
    fun extremeMinFirstName() {
        val name = makeValidName(first = "")
        assertFalse(name.isValid())
    }

    @Test
    fun minBoundaryFirstName() {
        val name = makeValidName(first = "A")
        assertTrue(name.isValid())
    }

    @Test
    fun minPlusOneFirstName() {
        val name = makeValidName(first = "Ab")
        assertTrue(name.isValid())
    }

    @Test
    fun maxMinusOneFirstName() {
        val name = makeValidName(first = "A".repeat(34))
        assertTrue(name.isValid())
    }

    @Test
    fun maxBoundaryFirstName() {
        val name = makeValidName(first = "A".repeat(35))
        assertTrue(name.isValid())
    }

    @Test
    fun maxPlusOneFirstName() {
        val name = makeValidName(first = "A".repeat(36))
        assertFalse(name.isValid())
    }

    @Test
    fun midFirstName() {
        val name = makeValidName(first = "Test-nameAbcdefghi")
        assertTrue(name.isValid())
    }

    @Test
    fun extremeMaxFirstName() {
        val name = makeValidName(first = "A".repeat(100))
        assertFalse(name.isValid())
    }

    @Test(expected = NullPointerException::class)
    fun invalidDataTypeNullFirstName() {
        val nullFirst: String = null as String
        makeValidName(first = nullFirst).isValid()
    }

    @Test
    fun numbersAndSymbolsFirstName() {
        val name = makeValidName(first = "John123!")
        assertFalse(name.isValid())
    }

    @Test
    fun spacesOnlyFirstName() {
        val name = makeValidName(first = "   ")
        assertFalse(name.isValid())
    }

    @Test
    fun punctuationOnlyFirstName() {
        val name = makeValidName(first = "---")
        assertFalse(name.isValid())
    }

    //end of first name tests
    //start of last name tests

    @Test
    fun extremeMinLastName() {
        val name = makeValidName(last = "")
        assertFalse(name.isValid())
    }

    @Test
    fun minBoundaryLastName() {
        val name = makeValidName(last = "D")
        assertTrue(name.isValid())
    }

    @Test
    fun minPlusOneLastName() {
        val name = makeValidName(last = "Do")
        assertTrue(name.isValid())
    }

    @Test
    fun maxMinusOneLastName() {
        val name = makeValidName(last = "D".repeat(34))
        assertTrue(name.isValid())
    }

    @Test
    fun maxBoundaryLastName() {
        val name = makeValidName(last = "D".repeat(35))
        assertTrue(name.isValid())
    }

    @Test
    fun maxPlusOneLastName() {
        val name = makeValidName(last = "D".repeat(36))
        assertFalse(name.isValid())
    }

    @Test
    fun midLastName() {
        val name = makeValidName(last = "Test-nameAbcdefghi")
        assertTrue(name.isValid())
    }

    @Test
    fun extremeMaxLastName() {
        val name = makeValidName(last = "D".repeat(100))
        assertFalse(name.isValid())
    }

    @Test(expected = NullPointerException::class)
    fun invalidDataTypeNullLastName() {
        val nullLast: String = null as String
        makeValidName(last = nullLast).isValid()
    }

    @Test
    fun numbersAndSymbolsLastName() {
        val name = makeValidName(last = "Doe@2026")
        assertFalse(name.isValid())
    }

    @Test
    fun spacesOnlyLastName() {
        val name = makeValidName(last = "   ")
        assertFalse(name.isValid())
    }

    @Test
    fun punctuationOnlyLastName() {
        val name = makeValidName(last = "...")
        assertFalse(name.isValid())
    }
}