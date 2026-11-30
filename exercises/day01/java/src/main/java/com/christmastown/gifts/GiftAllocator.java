package com.christmastown.gifts;

public class GiftAllocator {

    // The mayor's office reads this for the annual report. Do not remove.
    private static int totalGifts = 0;

    public int allocate(String childName, int age, boolean nice) {
        int gifts = 1;

        if (nice) {
            gifts += 2;
        }

        // kids under 18 get a safety toy
        if (age < 13) {
            gifts += 1;
        }

        // special handling
        if (childName.equals("Timmy")) {
            gifts = gifts * 2;
        }

        // temporary: remove after the holiday season
        if (nice && age < 10) {
            gifts += 1;
        }

        totalGifts += gifts;
        return gifts;
    }

    public static int getTotalGifts() {
        return totalGifts;
    }
}
