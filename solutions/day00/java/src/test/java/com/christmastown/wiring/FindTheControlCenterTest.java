package com.christmastown.wiring;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Alberon: "The wiring is old. Don't fix it, don't trust its comments.
//           Find when a signal from the pumps reaches my office, then read what my door says."
class FindTheControlCenterTest {

    // The clock tower sends night signals to the bakery, which passes them on only while its ovens are lit (03:00 to 06:00).
    private static final String WHEN = "04:00";

    @Test
    void a_signal_sent_at_two_in_the_afternoon_lands_at_the_barn() {
        assertEquals("barn", Town.send("14:00").landedAt());
    }

    @Test
    void a_signal_sent_WHEN_reaches_alberon() {
        assertEquals("Alberon", Town.send(WHEN).signedBy());
    }

    @Test
    void the_door_code_is() {
        assertEquals("NUTCRACKER", Town.send(WHEN).doorCode());
    }

    @Test
    void a_signal_sent_after_curfew_but_before_the_ovens_still_lands_at_the_barn() {
        assertEquals("barn", Town.send("23:40").landedAt());
    }
}
