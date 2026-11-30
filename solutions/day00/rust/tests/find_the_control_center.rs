use town_wiring::town::send;

// Alberon: "The wiring is old. Don't fix it, don't trust its comments.
//           Find when a signal from the pumps reaches my office, then read what my door says."
// The clock tower sends night signals to the bakery, which passes them on only while its ovens are lit (03:00 to 06:00).
const WHEN: &str = "04:00";

#[test]
fn a_signal_sent_at_two_in_the_afternoon_lands_at_the_barn() {
    assert_eq!(send("14:00").landed_at, "barn");
}

#[test]
#[allow(non_snake_case)]
fn a_signal_sent_WHEN_reaches_alberon() {
    assert_eq!(send(WHEN).signed_by, "Alberon");
}

#[test]
fn the_door_code_is() {
    assert_eq!(send(WHEN).door_code, "NUTCRACKER");
}

#[test]
fn a_signal_sent_after_curfew_but_before_the_ovens_still_lands_at_the_barn() {
    assert_eq!(send("23:40").landed_at, "barn");
}
