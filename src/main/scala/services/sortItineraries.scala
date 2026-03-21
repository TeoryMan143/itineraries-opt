package services

import data.{Itinerary, Route, RouteProps, ItineraryOps}

import scala.annotation.tailrec

def sortItineraries(list: List[Itinerary]):List[Itinerary] = {

  List()
}

def split[T](pivot: T, list: List[T])(using ord: Ordering[T]): (List[T], List[T]) = {
  list match {
    case Nil => (Nil, Nil)

    case head :: tail =>
      val (less, greater) = split(pivot, tail)

      if (ord.lt(head, pivot))
        (head :: less, greater)
      else
        (less, head :: greater)
  }
}