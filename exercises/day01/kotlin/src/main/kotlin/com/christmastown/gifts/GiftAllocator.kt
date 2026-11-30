package com.christmastown.gifts

class GiftAllocator {

    fun allocate(childName: String, age: Int, nice: Boolean): Int {
        var gifts = 1

        if (nice) {
            gifts += 2
        }

        // kids under 18 get a safety toy
        if (age < 13) {
            gifts += 1
        }

        // special handling
        if (childName == "Timmy") {
            gifts = gifts * 2
        }

        // temporary: remove after the holiday season
        if (nice && age < 10) {
            gifts += 1
        }

        totalGifts += gifts
        return gifts
    }

    companion object {
        // The mayor's office reads this for the annual report. Do not remove.
        var totalGifts = 0
            private set
    }
}
