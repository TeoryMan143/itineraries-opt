package services

import data.{Itinerary, ItineraryOps}

import scala.annotation.tailrec

class ItinerariesDnCOptimizer extends ItinerariesOptimizer {
  def optimizeTravelTime(itineraries: List[Itinerary]): List[(Itinerary, Int)] = {
    val itsWithTime = buildTuple(itineraries, ItineraryOps.totalDuration)
    quickSort(itsWithTime)
  }

  def optimizeNumberTransfers(itineraries: List[Itinerary]): List[(Itinerary, Int)] = {
    val itsWithTransfers = buildTuple(itineraries, ItineraryOps.busChanges)
    quickSort(itsWithTransfers)
  }

  private def minimize[A](
                           itineraries: List[Itinerary],
                           metric: Itinerary => A,
                           isValid: A => Boolean = (_: A) => true
                         )(using ord: Ordering[A]): List[(Itinerary, A)] = {
    val itsWithMetric = filterList(buildTuple(itineraries, metric), (_, m) => isValid(m))
    val sorted = quickSort(itsWithMetric)
    val min = sorted.head._2

    @tailrec
    def loop(its: List[(Itinerary, A)], acc: List[(Itinerary, A)] = Nil): List[(Itinerary, A)] = {
      its match {
        case Nil => acc
        case h :: t =>
          if acc.length == 3 then acc
          else if ord.equiv(h._2, min) then loop(t, h :: acc)
          else loop(t, acc)
      }
    }

    loop(sorted)
  }

  def optimizeDistance(itineraries: List[Itinerary]): List[(Itinerary, Int)] =
    minimize(itineraries, ItineraryOps.totalDistance)

  def optimizeOperatorChanges(itineraries: List[Itinerary]): List[(Itinerary, Int)] =
    minimize(itineraries, ItineraryOps.operatorChanges)

  def optimizeArrivalTime(itineraries: List[Itinerary], hour: Int, minute: Int): List[(Itinerary, Int)] =
    minimize(itineraries, ItineraryOps.waitingMinutes(_, s"${hour}:${minute}"), _ >= 0)
}
