package com.christmastown.wiring

// Keeps what nobody claimed for the morning round.
class PostOffice(morningRound: Node) extends Node:
  def receive(signal: Signal): Delivery = morningRound.receive(signal)
