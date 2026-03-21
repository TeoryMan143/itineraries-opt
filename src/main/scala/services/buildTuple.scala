package services

import data.Itinerary

import scala.annotation.tailrec

def buildTuple[A](itineraries: List[Itinerary], f : Itinerary => A): List[(Itinerary, A)] = {
  @tailrec
  def loop(itineraries: List[Itinerary], acc: List[(Itinerary, A)] = Nil): List[(Itinerary, A)] = {
    itineraries match {
      case Nil => acc
      case it :: rest => loop(rest, (it, f(it)) :: acc)
    }
  }
  loop(itineraries)
}