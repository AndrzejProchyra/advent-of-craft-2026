package com.christmastown.wiring

// Alberon: "The wiring is old. Don't fix it, don't trust its comments.
//           Find when a signal from the pumps reaches my office, then read what my door says."
private val WHEN = "??:??"

class FindTheControlCenterSuite extends munit.FunSuite:

  test("a signal sent at two in the afternoon lands at the barn") {
    assertEquals(Town.send("14:00").landedAt, "barn")
  }

  test("a signal sent WHEN reaches Alberon") {
    assertEquals(Town.send(WHEN).signedBy, "Alberon")
  }

  test("the door code is") {
    assertEquals(Town.send(WHEN).doorCode, "???")
  }
