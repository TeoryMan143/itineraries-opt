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


private def reverse(routes: List[Route]) : List[Route] = {
  @tailrec
  def loop(routes: List[Route], acc: List[Route] = Nil): List[Route] = {
    routes match {
      case Nil => acc
      case h :: t => loop(t, h :: acc)
    }
  }
  loop(routes)
}

private def searchPossible(origin:String, destination: String, routes: List[Route], visited: List[String], it: Itinerary): List[Itinerary] = {
  if (origin == destination) List(reverse(it))
  else {
    val possibleRoutes = routesFrom(origin, routes);
    dfsRoutes(possibleRoutes, destination, routes, visited, it)
  }
}

private def dfsRoutes(searchList: List[Route], destination: String, routes: List[Route], visited: List[String], it: Itinerary): List[Itinerary] = {
  if (searchList.isEmpty) Nil
  else {
    val currentRoute = searchList.head
    val nextCity = RouteProps.destination(searchList.head);
    if (visited.contains(nextCity)) dfsRoutes(searchList.tail, destination, routes, visited, it)
    else {
      val newVisited = nextCity :: visited
      val newIt = currentRoute :: it
      val nextResult = searchPossible(nextCity, destination, routes, newVisited, newIt)
      val restResults = dfsRoutes(searchList.tail, destination, routes, visited, it)
      nextResult ++ restResults
    }
  }
}

def generateItineraries(routes:List[Route], c1:String, c2:String): List[Itinerary] = {
  searchPossible(c1, c2, routes, List(c1), Nil)
}