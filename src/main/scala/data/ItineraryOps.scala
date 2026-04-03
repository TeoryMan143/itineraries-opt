package data

import scala.annotation.tailrec
import scala.math.Ordering

object ItineraryOps {
  private def toMinutes(time: String): Int = {
    val parts = time.split(":")
    val hours = parts(0).toInt
    val minutes = parts(1).toInt
    hours * 60 + minutes
  }

  private def durationToMinutes(duration: String): Int = toMinutes(duration)

  private def arrivalTime(route: Route): Int = {
    val departure = toMinutes(RouteProps.departure(route))
    val duration = durationToMinutes(RouteProps.duration(route))
    (departure + duration) % (24 * 60)
  }

  private def waitingTime(r1: Route, r2: Route): Int = {
    val arrival = arrivalTime(r1)
    val nextDeparture = toMinutes(RouteProps.departure(r2))

    if (nextDeparture >= arrival)
      nextDeparture - arrival
    else
      (24 * 60 - arrival) + nextDeparture
  }

  def waitingMinutes(itinerary: Itinerary, appointment: String): Int = {

    itinerary match {
      case Nil => 0

      case _ =>
        val lastRoute = itinerary.last
        val arrival = arrivalTime(lastRoute)
        val appointmentTime = toMinutes(appointment)

        appointmentTime - arrival
    }
  }

  def totalDuration(itinerary: Itinerary): Int = {

    @tailrec
    def loop(itinerary: Itinerary, acc: Int): Int = {
      itinerary match {
        case Nil => acc

        case route::Nil =>
          acc + durationToMinutes(RouteProps.duration(route))

        case r1 :: r2 :: rest =>
          val dur = durationToMinutes(RouteProps.duration(r1))
          val wait = waitingTime(r1, r2)

          loop(r2 :: rest, acc + dur + wait)
      }
    }
    loop(itinerary, 0)
  }

  def busChanges(itinerary: Itinerary): Int = {
    @tailrec
    def loop(itinerary: Itinerary, acc: Int): Int = {
      itinerary match {
        case Nil => acc
        case route::Nil => acc
        case route::rest => loop(rest, acc +1)
      }
    }

    loop(itinerary, 0)
  }

  def totalDistance(itinerary: Itinerary): Int = {
    @tailrec
    def loop(itinerary: Itinerary, acc: Int): Int = {
      itinerary match {
        case Nil => acc
        case route::rest => loop(rest, acc+ RouteProps.distance(route))
      }
    }
    loop(itinerary, 0)
  }

  def operatorChanges(itinerary: Itinerary): Int = {
    @tailrec
    def loop(itinerary: Itinerary, acc: Int):Int = {
      itinerary match {
        case Nil=> acc
        case _ :: Nil => acc
        case route1 :: route2 :: rest =>
          val change =
            if(RouteProps.operator(route1) != RouteProps.operator(route2)) 1
            else 0
          loop(route2::rest, acc+change)
      }
    }
    loop(itinerary, 0)
  }

  def toString(itinerary: Itinerary): String = {

    @tailrec
    def loop(it: Itinerary, acc: List[String]): List[String] = {
      it match {
        case Nil => acc

        case r :: rest =>
          val segment =
            s"${RouteProps.origin(r)} -> ${RouteProps.destination(r)} " +
              s"| dep: ${RouteProps.departure(r)} " +
              s"| dur: ${RouteProps.duration(r)}"

          loop(rest, segment :: acc)
      }
    }

    loop(itinerary, Nil).reverse.mkString("\n")
  }
  
}


