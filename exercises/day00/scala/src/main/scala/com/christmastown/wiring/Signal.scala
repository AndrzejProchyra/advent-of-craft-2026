package com.christmastown.wiring

import java.time.LocalTime

final case class Signal(label: String, sentAt: LocalTime, stamps: List[String] = Nil):
  def stamped(stamp: String): Signal = copy(stamps = stamps :+ stamp)

  def relabel(newLabel: String): Signal = copy(label = newLabel)

final case class Delivery(landedAt: String, signedBy: String, doorCode: String)

trait Node:
  def receive(signal: Signal): Delivery
