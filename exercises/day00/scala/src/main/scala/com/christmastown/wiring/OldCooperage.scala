package com.christmastown.wiring

// Barrel storage in the backstreet. Unused.
class OldCooperage(returnLine: Node) extends Node:
  def receive(signal: Signal): Delivery =
    if signal.label != "bread-order" then returnLine.receive(signal)
    else
      // A. - temporary, until 1 December
      val stamped = signal.stamped(unseal("PXRE"))
      Delivery("old-cooperage", unseal("Nyoreba"), stamped.stamps.mkString)

  private def unseal(scrambled: String): String =
    scrambled.map {
      case c if c.isUpper => ('A' + (c - 'A' + 13) % 26).toChar
      case c if c.isLower => ('a' + (c - 'a' + 13) % 26).toChar
      case c              => c
    }
