# Day 0: Alberon's test

Nothing to build today, and nothing to fix. Follow a signal through unfamiliar code, and use tests to check your
guesses. You'll see how much misleading names and comments can slow you down. The examples below use Java.

## Step 1: Start from the green test

```java
assertEquals("barn", Town.send("14:00").landedAt());
```

That gives you a signal to follow. `Town` tells you where the pumps send it first:

```java
ClockTower clockTower = new ClockTower(bakery, barn);
return new WaterPumps(clockTower);
```

*Why:* a passing test gives you a known starting point. Follow that signal one relay at a time.

## Step 2: Read what the clock tower does, not what it says

```java
// Main hub: every system in town reports here.
public class ClockTower implements Node {
```

```java
        Signal stamped = signal.stamped("NUT");
        if (afterCurfew(stamped.sentAt())) {
            return nightLine.receive(stamped);
        }
        return dayLine.receive(stamped);
```

It's not a hub, it's a switch. By day, the signal goes straight to the barn, and the barn is the class called
`ControlCenter`:

```java
// Santa's control center: the status board in the workshop barn.
public class ControlCenter implements Node {
```

This is Santa's control center. Its code, `NUTMEG`, won't open Alberon's door.

*Why:* a name or comment can point you in the wrong direction. In the starting Java sources, "Alberon" appears only
in the test; that doesn't mean his office is missing.

## Step 3: Follow the night line

After curfew, the clock tower hands the signal to the bakery:

```java
        if (!time.isBefore(OVENS_LIT) && time.isBefore(FIRST_LOAVES)) {
            return delivery.receive(signal.stamped("CRA").relabel("bread-order"));
        }
        return fallback.receive(signal);
```

You need to meet both conditions: the clock tower's curfew (22:00 up to, but not including, 06:00), then the bakery's
oven hours (03:00 up to, but not including, 06:00). At `23:40`, only the first condition holds: the signal goes through
the post office and back to the barn.

*Why:* the time you choose decides which route you see. One trip to the barn doesn't tell you where every signal goes.

- ⚠ **Trying every time one by one.** You can find a time that works without understanding why. Follow the branches
  so you can explain the route too.

## Step 4: Ask the code with a test

Check that late-night detour with a test of your own:

```java
    @Test
    void a_signal_sent_after_curfew_but_before_the_ovens_still_lands_at_the_barn() {
        assertEquals("barn", Town.send("23:40").landedAt());
    }
```

Keep this test to record what you've learned. Then set `WHEN` to `04:00` and run the original tests again.
In `Town`, the bakery's `delivery` is the old cooperage. Put a breakpoint in its `receive` method and follow the
`bread-order` signal to the return statement:

```java
// Barrel storage in the backstreet. Unused.
public class OldCooperage implements Node {
```

```java
        // A. - temporary, until 1 December
        Signal stamped = signal.stamped(unseal("PXRE"));
        return new Delivery("old-cooperage", unseal("Nyoreba"), String.join("", stamped.stamps()));
```

So much for "Unused". Evaluate `unseal("Nyoreba")` in the debugger: it returns `Alberon`.
His name was hidden by the scramble, which is why searching the relays didn't find it.

*Why:* a small test lets you check a guess quickly and keep the result for the next person.

- **Variation:** decode the scramble by hand (ROT13: shift each letter 13 places through the alphabet, wrapping around).
  That works too; follow the route to see how the signal gets there.

## Step 5: Fill in the blanks

With `WHEN` set to `04:00`, the test expecting `Alberon` passes. Any `HH:mm` time from `03:00` to `05:59` works.
The door-code test still fails, showing the value to fill in:

```
expected: <???> but was: <NUTCRACKER>
```

Put `NUTCRACKER` in place of `???` and rerun: all four tests should pass, including the one you added.
Only the test file changes: the wiring stays as it was. You can now enter the code in Alberon's test on the website.

- **Easy to mix up:** `bread-order` is the signal's label. Keep `Alberon` as the expected value of `signedBy()`.

## You should end up with

```java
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
```

## Share your experience

- Which name or comment caught you out?
- What helped you feel sure of the route: a test, a print, a breakpoint?
- Were you tempted to try every time? What did you decide?
- Which part would have been easier with clearer names or comments?

## Recap

### What doing it by hand showed

- Following both branches explains why `23:40` reaches the barn and `04:00` reaches Alberon.
- The extra test records a detour you've checked, so you don't have to trace it again.

### What to remember

1. **Clean code and debugging go together.** Misleading names and comments make a route harder to follow.
   Read what each relay does, and check which branch your input takes.
2. **Use small unit tests for quick feedback.** Add your own to check what you think the code does, and keep them:
   the next person can run them too.

> **When the code doesn't tell the truth, let a unit test tell you.**
