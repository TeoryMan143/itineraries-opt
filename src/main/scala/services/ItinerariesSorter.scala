package services

import data.{Itinerary, ItineraryOps}

import scala.annotation.tailrec

object ItinerariesSorter {
  given orderingBySecond[A, B](using ordB: Ordering[B]): Ordering[(A, B)] with {
    def compare(a: (A, B), b: (A, B)): Int =
      ordB.compare(a._2, b._2)
  }

  def optimizeBy[A](
                     itineraries: List[Itinerary],
                     metric: Itinerary => A,
                     valid: A => Boolean = (_: A) => true
                   )(using ord: Ordering[A]): List[(Itinerary, A)] = {

    val tuples =
      quickSort(buildTuple(itineraries, metric))
        .filter(t => valid(t._2))

    tuples match {
      case Nil => Nil

      case (_, bestValue) :: _ => {

        @tailrec
        def collect(
                     remaining: List[(Itinerary, A)],
                     acc: List[(Itinerary, A)]
                   ): List[(Itinerary, A)] = {

          if acc.length >= 3 then acc.reverse
          else
            remaining match {
              case Nil => acc.reverse

              case (it, value) :: rest =>
                if ord.equiv(value, bestValue) then
                  collect(rest, (it, value) :: acc)
                else
                  acc.reverse
            }
        }

        collect(tuples, List.empty[(Itinerary, A)])
      }
    }
  }

  def optimizeDistance(itineraries: List[Itinerary]) =
    optimizeBy(itineraries, ItineraryOps.totalDistance)

  def optimizeOperatorChanges(itineraries: List[Itinerary]) =
    optimizeBy(itineraries, ItineraryOps.operatorChanges)

  def optimizeWaitingTime(
                           itineraries: List[Itinerary],
                           appointment: String
                         ) =
    optimizeBy(
      itineraries,
      it => ItineraryOps.waitingMinutes(it, appointment),
      _ > 0
    )
    
  def optimizeTravelTime(itineraries: List[Itinerary]): List[(Itinerary,Int)] = {
    val itsWithTime = buildTuple(itineraries, ItineraryOps.totalDuration)
    quickSort(itsWithTime)
  }

  def optimizeNumberTransfers(itineraries: List[Itinerary]): List[(Itinerary,Int)] = {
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
