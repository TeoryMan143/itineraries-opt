package services

import data.{Itinerary, ItineraryOps}

import scala.annotation.tailrec

object ItinerariesSorter {
  given orderingBySecond[A, B](using ordB: Ordering[B]): Ordering[(A, B)] with {
    def compare(a: (A, B), b: (A, B)): Int =
      ordB.compare(a._2, b._2)
  }

  private def getSmallest[A](l: List[A])(implicit ord: Ordering[A]): A = {
    @tailrec
    def loop(l: List[A], min: A): A = {
      l match {
        case Nil => min
        case h :: t =>
          val smaller = if ord.lt(h, min) then h else min
          loop(t, smaller)
      }
    }

    loop(l, l.head)
  }

  private def filterList[A](l: List[A], isValid: A => Boolean): List[A] = {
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

  private def minimize[A](
                           itineraries: List[Itinerary],
                           metric: Itinerary => A,
                           isValid: A => Boolean = (_: A) => true
                         )(using ord: Ordering[A]): List[(Itinerary, A)] = {
    val itsWithMetric = filterList(buildTuple(itineraries, metric), (_, m) => isValid(m))
    val (_, min) = getSmallest(itsWithMetric)(using orderingBySecond)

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

    loop(itsWithMetric)
  }

  def optimizeDistance(itineraries: List[Itinerary]): List[(Itinerary, Int)] =
    minimize(itineraries, ItineraryOps.totalDistance)

  def optimizeOperatorChanges(itineraries: List[Itinerary]): List[(Itinerary, Int)] =
    minimize(itineraries, ItineraryOps.operatorChanges)


  def optimizeArrivalTime(
                           itineraries: List[Itinerary],
                           hour: Int,
                           minute: Int
                         ): List[(Itinerary, Int)] =
    minimize(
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
