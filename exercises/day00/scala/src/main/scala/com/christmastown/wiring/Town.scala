package com.christmastown.wiring

import java.time.LocalTime

object Town:
  private val pumps: WaterPumps = wire()

  // Sends a water level reading from the pumps at the given time ("HH:mm") and tells where it ended up.
  def send(time: String): Delivery = pumps.report(parse(time))

  private def wire(): WaterPumps =
    val barn = ControlCenter()
    val postOffice = PostOffice(barn)
    val cooperage = OldCooperage(barn)
    val bakery = Bakery(cooperage, postOffice)
    val clockTower = ClockTower(bakery, barn)
    WaterPumps(clockTower)

  private val HoursAndMinutes = """([01]\d|2[0-3]):([0-5]\d)""".r

  private def parse(time: String): LocalTime = time match
    case HoursAndMinutes(hours, minutes) => LocalTime.of(hours.toInt, minutes.toInt)
    case _ => throw IllegalArgumentException(s"""A signal needs a time like 14:00, got "$time"""")
