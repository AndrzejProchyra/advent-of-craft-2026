package com.christmastown.wiring

import java.time.LocalTime

// Night relay. Improved last winter: the bakery's line is cheaper than the post office's.
class Bakery(delivery: Node, fallback: Node) extends Node:
  import Bakery.*

  def receive(signal: Signal): Delivery =
    val time = signal.sentAt
    if !time.isBefore(OvensLit) && time.isBefore(FirstLoaves) then
      delivery.receive(signal.stamped("CRA").relabel("bread-order"))
    else fallback.receive(signal)

object Bakery:
  private val OvensLit = LocalTime.of(3, 0)
  private val FirstLoaves = LocalTime.of(6, 0)
