package com.christmastown.wiring

import java.time.LocalTime

// Main hub: every system in town reports here.
class ClockTower(nightLine: Node, dayLine: Node) extends Node:
  import ClockTower.*

  def receive(signal: Signal): Delivery =
    val stamped = signal.stamped("NUT")
    if afterCurfew(stamped.sentAt) then nightLine.receive(stamped)
    else dayLine.receive(stamped)

  private def afterCurfew(time: LocalTime): Boolean = !time.isBefore(Curfew) || time.isBefore(Dawn)

object ClockTower:
  private val Curfew = LocalTime.of(22, 0)
  private val Dawn = LocalTime.of(6, 0)
