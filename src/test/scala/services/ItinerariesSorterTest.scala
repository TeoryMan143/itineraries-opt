package services

import data.getRoutes

import org.scalatest.funsuite.AnyFunSuite

class ItinerariesSorterTest extends AnyFunSuite{

  private val itineraries = generateItineraries(getRoutes("toy"), "Bogota", "Cartagena")

  test("should generate at least one itinerary") {
    assert(itineraries.nonEmpty)
  }

  test("optimizeDistance returns shortest routes") {
    val result = ItinerariesSorter.optimizeDistance(itineraries)

    assert(result.nonEmpty)

    val distances = result.map(_._2)
    assert(distances == distances.sorted)
    assert(result.length <= 3)
  }

  test("best distance should be via Medellin") {
    val result = ItinerariesSorter.optimizeDistance(itineraries)

    val bestDistance = result.head._2
    assert(bestDistance == 1055)
  }

  test("optimizeTravelTime sorts by total duration") {
    val result = ItinerariesSorter.optimizeTravelTime(itineraries)

    val times = result.map(_._2)
    assert(times == times.sorted)
  }

  test("optimizeNumberTransfers sorts by transfers") {
    val result = ItinerariesSorter.optimizeNumberTransfers(itineraries)

    val transfers = result.map(_._2)
    assert(transfers == transfers.sorted)
  }

  test("optimizeOperatorChanges minimizes operator switches") {
    val result = ItinerariesSorter.optimizeOperatorChanges(itineraries)

    assert(result.nonEmpty)

    val changes = result.map(_._2)
    assert(changes.forall(_ == changes.head))
  }

  test("optimizeArrivalTime respects time constraint") {
    val result = ItinerariesSorter.optimizeArrivalTime(itineraries, 20, 0)

    assert(result.forall(_._2 >= 0))
  }
}
