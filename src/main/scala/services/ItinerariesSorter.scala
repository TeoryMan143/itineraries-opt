package services

import data.{Itinerary, ItineraryOps}

import scala.annotation.tailrec

object ItinerariesSorter {
  given orderingBySecond[A, B](using ordB: Ordering[B]): Ordering[(A, B)] with {
    def compare(a: (A, B), b: (A, B)): Int =
      ordB.compare(a._2, b._2)
  }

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
