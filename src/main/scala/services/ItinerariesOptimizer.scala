package services

import data.{Itinerary, ItineraryOps}

import scala.annotation.tailrec

trait ItinerariesOptimizer {
  given orderingBySecond[A, B](using ordB: Ordering[B]): Ordering[(A, B)] with {
    def compare(a: (A, B), b: (A, B)): Int =
      ordB.compare(a._2, b._2)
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

  def filterList[A](l: List[A], isValid: A => Boolean): List[A] = {
    @tailrec
    def loop(l: List[A], acc: List[A] = Nil): List[A] = {
      l match {
        case Nil => acc
        case h :: t => {
          if isValid(h) then loop(t, h :: acc)
          else loop(t, acc)
        }
      }
    }

    loop(l)
  }

  def optimizeTravelTime(itineraries: List[Itinerary]): List[(Itinerary, Int)]

  def optimizeNumberTransfers(itineraries: List[Itinerary]): List[(Itinerary, Int)]

  def optimizeDistance(itineraries: List[Itinerary]): List[(Itinerary, Int)]

  def optimizeOperatorChanges(itineraries: List[Itinerary]): List[(Itinerary, Int)]

  def optimizeArrivalTime(itineraries: List[Itinerary], hour: Int, minute: Int): List[(Itinerary, Int)]
}
