package com.example.coffeeselector

import com.example.coffeeselector.data.model.NameDataClass
import java.util.Calendar
import java.util.Date
import com.example.coffeeselector.data.model.UserDataClass
import org.junit.Test
import org.junit.Assert.assertTrue
import org.junit.Assert.assertFalse


class UserUnitTest {

    private fun makeValidUser(
        username: String ="ValidUser1",
        name: NameDataClass =  NameDataClass("Valid", "Name"),
        phoneNo: String = "07123456789",
        dateOfBirth: Date? = getDateThisDifference(years = -30, days = 0)
    ): UserDataClass {
        return UserDataClass(
            id = "doc_1",
            username = username,
            name = name,
            phoneNo = phoneNo,
            dateOfBirth = dateOfBirth
        )
    }
    private fun getDateThisDifference(years: Int, days: Int ): Date {
        return Calendar.getInstance().apply {
            add(Calendar.YEAR, years)
            add(Calendar.DAY_OF_YEAR, days)
        }.time
    }

    //Standard user
    @Test
    fun userIsValid() {
        val user = makeValidUser()
        assertTrue(user.validate().isEmpty())
        assertTrue(user.isValid())
    }

    //No date of birth
    @Test
    fun nullDOB() {
        val user = makeValidUser(dateOfBirth = null)
        assertTrue(user.isValid())
    }

    //start of username tests
    @Test
    fun extremeMinUsername() {
        val user = makeValidUser(username = "")
        assertFalse(user.isValid())
    }

    @Test
    fun minMinusOneUsername() {
        val user = makeValidUser(username = "ab")
        assertFalse(user.isValid())
    }

    @Test
    fun minBoundaryUsername() {
        val user = makeValidUser(username = "abc")
        assertTrue(user.isValid())
    }

    @Test
    fun minPlusOneUsername() {
        val user = makeValidUser(username = "abcd")
        assertTrue(user.isValid())
    }

    @Test
    fun maxMinusOneUsername() {
        val user = makeValidUser(username = "a".repeat(19))
        assertTrue(user.isValid())
    }

    @Test
    fun maxBoundaryUsername() {
        val user = makeValidUser(username = "a".repeat(20))
        assertTrue(user.isValid())
    }

    @Test
    fun maxPlusOneUsername() {
        val user = makeValidUser(username = "a".repeat(21))
        assertFalse(user.isValid())
    }

    @Test
    fun midUsername() {
        val user = makeValidUser(username = "user_12345")
        assertTrue(user.isValid())
    }

    @Test
    fun extremeMaxUsername() {
        val user = makeValidUser(username = "a".repeat(100))
        assertFalse(user.isValid())
    }

    @Test(expected = NullPointerException::class)
    fun invalidDataTypeNullUsername() {
        val nullUsername: String = null as String
        makeValidUser(username = nullUsername).isValid()
    }

    @Test
    fun specialCharactersUsername() {
        val user = makeValidUser(username = "User-name!")
        assertFalse(user.isValid())
    }

    @Test
    fun spacesOnlyUsername() {
        val user = makeValidUser(username = "   ")
        assertFalse(user.isValid())
    }
    //username tests end

    //Date of birth tests start
    @Test
    fun extremeMinDateOfBirth() {
        val user = makeValidUser(dateOfBirth = getDateThisDifference(years = -120, days = 0))
        assertTrue(user.isValid())
    }

    @Test
    fun maxMinusOneDateOfBirth() {
        val user = makeValidUser(dateOfBirth = getDateThisDifference(years = -13, days = -1))
        assertTrue(user.isValid())
    }

    @Test
    fun maxBoundaryDateOfBirth() {
        val user = makeValidUser(dateOfBirth = getDateThisDifference(years = -13, days = 0))
        assertTrue(user.isValid())
    }

    @Test
    fun maxPlusOneDateOfBirth() {
        val user = makeValidUser(dateOfBirth = getDateThisDifference(years = -13, days = 1))
        assertFalse(user.isValid())
    }

    @Test
    fun midDateOfBirth() {
        val user = makeValidUser(dateOfBirth = getDateThisDifference(years = -30, days = 0))
        assertTrue(user.isValid())
    }

    @Test
    fun extremeMaxDateOfBirth() {
        val user = makeValidUser(dateOfBirth = getDateThisDifference(years = 0, days = 1))
        assertFalse(user.isValid())
    }

    @Test
    fun nullDateOfBirth() {
        val user = makeValidUser(dateOfBirth = null)
        assertTrue(user.isValid())
    }
    //end of date of birth tests

    //start of phoneNo tests
    @Test
    fun extremeMinPhoneNo() {
        val user = makeValidUser(phoneNo = "")
        assertFalse(user.isValid())
    }

    @Test
    fun minMinusOnePhoneNo() {
        val user = makeValidUser(phoneNo = "0712345678")
        assertFalse(user.isValid())
    }

    @Test
    fun minBoundaryPhoneNo() {
        val user = makeValidUser(phoneNo = "07123456789")
        assertTrue(user.isValid())
    }

    @Test
    fun minPlusOnePhoneNo() {
        val user = makeValidUser(phoneNo = "07123 456789")
        assertTrue(user.isValid())
    }

    @Test
    fun maxMinusOnePhoneNo() {
        val user = makeValidUser(phoneNo = "+44 7 1 2 3 4 5 6 7 89")
        assertTrue(user.isValid())
    }

    @Test
    fun maxBoundaryPhoneNo() {
        val user = makeValidUser(phoneNo = "+44 7 1 2 3 4 5 6 7 8 9")
        assertTrue(user.isValid())
    }

    @Test
    fun maxPlusOnePhoneNo() {
        val user = makeValidUser(phoneNo = "+44 7 1 2 3 4 5 6 7 8 90")
        assertFalse(user.isValid())
    }

    @Test
    fun midPhoneNo() {
        val user = makeValidUser(phoneNo = "+44 7123 456789")
        assertTrue(user.isValid())
    }

    @Test
    fun extremeMaxPhoneNo() {
        val user = makeValidUser(phoneNo = "07123456789000000000")
        assertFalse(user.isValid())
    }

    @Test(expected = NullPointerException::class)
    fun invalidDataTypeNullPhoneNo() {
        val nullPhoneNo: String = null as String
        makeValidUser(phoneNo = nullPhoneNo).isValid()
    }

    @Test
    fun lettersInPhoneNo() {
        val user = makeValidUser(phoneNo = "0712345678a")
        assertFalse(user.isValid())
    }

    @Test
    fun wrongCountryCodePhoneNo() {
        val user = makeValidUser(phoneNo = "+17123456789")
        assertFalse(user.isValid())
    }

    @Test
    fun doubleSpacesPhoneNo() {
        val user = makeValidUser(phoneNo = "07123  456789")
        assertFalse(user.isValid())
    }
    //end of phone tests



}