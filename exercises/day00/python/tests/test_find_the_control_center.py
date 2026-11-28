from town_wiring.town import send

# Alberon: "The wiring is old. Don't fix it, don't trust its comments.
#           Find when a signal from the pumps reaches my office, then read what my door says."
WHEN = "??:??"


def test_a_signal_sent_at_two_in_the_afternoon_lands_at_the_barn():
    assert send("14:00").landed_at == "barn"


def test_a_signal_sent_WHEN_reaches_alberon():
    assert send(WHEN).signed_by == "Alberon"


def test_the_door_code_is():
    assert send(WHEN).door_code == "???"
