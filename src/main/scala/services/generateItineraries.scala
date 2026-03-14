package services

import data.{Itinerary, Route, RouteProps}

import scala.annotation.tailrec

@tailrec
def routesFrom(origin: String, routes: List[Route], acc: List[Route] = List()): List[Route] =
  routes match {
    case Nil => acc
    case r :: rest =>
      if (RouteProps.origin(r) == origin) routesFrom(origin, rest, r :: acc)
      else routesFrom(origin, rest, acc)
  }

def generateItineraries(startingPoint: String, destiny: String): List[Itinerary] = {
  List()
}