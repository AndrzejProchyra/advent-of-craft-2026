package com.christmastown.wiring

import kotlin.test.Test
import kotlin.test.assertEquals

// Alberon: "The wiring is old. Don't fix it, don't trust its comments.
//           Find when a signal from the pumps reaches my office, then read what my door says."
// The clock tower sends night signals to the bakery, which passes them on only while its ovens are lit (03:00 to 06:00).
private const val WHEN = "04:00"

class FindTheControlCenterTest {

    @Test
    fun `a signal sent at two in the afternoon lands at the barn`() {
        assertEquals("barn", Town.send("14:00").landedAt)
    }

    @Test
    fun `a signal sent WHEN reaches Alberon`() {
        assertEquals("Alberon", Town.send(WHEN).signedBy)
    }

    @Test
    fun `the door code is`() {
        assertEquals("NUTCRACKER", Town.send(WHEN).doorCode)
    }

    @Test
    fun `a signal sent after curfew but before the ovens still lands at the barn`() {
        assertEquals("barn", Town.send("23:40").landedAt)
    }
}
