package services

import data.{Itinerary, ItineraryOps}

import scala.annotation.tailrec

object ItinerariesSorter {
  given orderingBySecond[A, B](using ordB: Ordering[B]): Ordering[(A, B)] with {
    def compare(a: (A, B), b: (A, B)): Int =
      ordB.compare(a._2, b._2)
  }

  private def optimizeBy[A](
                     itineraries: List[Itinerary],
                     metric: Itinerary => A,
                     valid: A => Boolean = (_: A) => true
                   )(using ord: Ordering[A]): List[(Itinerary, A)] = {

    val sorted = quickSort(buildTuple(itineraries, metric))

    @tailrec
    def skipInvalid(
                     remaining: List[(Itinerary, A)]
                   ): List[(Itinerary, A)] =
      remaining match {
        case Nil => Nil
        case (_, value) :: rest =>
          if valid(value) then remaining
          else skipInvalid(rest)
      }

    val tuples = skipInvalid(sorted)

    tuples match {
      case Nil => Nil

      case (_, bestValue) :: _ =>

        @tailrec
        def collect(
                     remaining: List[(Itinerary, A)],
                     acc: List[(Itinerary, A)]
                   ): List[(Itinerary, A)] =
          if acc.length >= 3 then reverse(acc)
          else
            remaining match {
              case Nil => reverse(acc)

              case (it, value) :: rest =>
                if valid(value) && ord.equiv(value, bestValue) then
                  collect(rest, (it, value) :: acc)
                else
                  reverse(acc)
            }

        collect(tuples, Nil)
    }
  }

  def optimizeDistance(itineraries: List[Itinerary]): List[(Itinerary, Int)] =
    optimizeBy(itineraries, ItineraryOps.totalDistance)

  def optimizeOperatorChanges(itineraries: List[Itinerary]): List[(Itinerary, Int)] =
    optimizeBy(itineraries, ItineraryOps.operatorChanges)


  def optimizeArrivalTime(
                           itineraries: List[Itinerary],
                           hour: Int,
                           minute: Int
                         ): List[(Itinerary, Int)] =
    optimizeBy(
      itineraries,
      it => ItineraryOps.waitingMinutes(it, s"${hour}:${minute}"),
      _ >= 0
    )

  def optimizeTravelTime(itineraries: List[Itinerary]): List[(Itinerary, Int)] = {
    val itsWithTime = buildTuple(itineraries, ItineraryOps.totalDuration)
    quickSort(itsWithTime)
  }

  def optimizeNumberTransfers(itineraries: List[Itinerary]): List[(Itinerary, Int)] = {
    val itsWithTransfers = buildTuple(itineraries, ItineraryOps.busChanges)
    quickSort(itsWithTransfers)
  }

  def formatResults(results: List[(Itinerary, Int | Double)]): String = {
    @tailrec
    def loop(res: List[(Itinerary, Int | Double)], acc: String): String = {
      res match {
        case Nil => acc
        case (it, value) :: rest =>
          val formatted =
            s"""
               |========================
               |Itinerary:
               |${ItineraryOps.toString(it)}
               |Metric: $value
               |========================
               |""".stripMargin

          loop(rest, acc + formatted)
      }
    }

    loop(results, "")
  }
}
