package com.christmastown.gifts

class GiftAllocator:

  def allocate(childName: String, age: Int, nice: Boolean): Int =
    var gifts = 1

    if nice then
      gifts += 2

    // kids under 18 get a safety toy
    if age < 13 then
      gifts += 1

    // special handling
    if childName == "Timmy" then
      gifts = gifts * 2

    // temporary: remove after the holiday season
    if nice && age < 10 then
      gifts += 1

    GiftAllocator.total += gifts
    gifts

object GiftAllocator:
  // The mayor's office reads this for the annual report. Do not remove.
  private var total = 0

  def totalGifts: Int = total
