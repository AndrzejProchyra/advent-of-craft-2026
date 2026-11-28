package com.christmastown.wiring

// Santa's control center: the status board in the workshop barn.
class ControlCenter extends Node:
  def receive(signal: Signal): Delivery =
    val stamped = signal.stamped("MEG")
    Delivery("barn", "Santa's Workshop", stamped.stamps.mkString)
