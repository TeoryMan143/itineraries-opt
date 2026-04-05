package services

import data.getRoutes

import org.scalatest.funsuite.AnyFunSuite

class ItinerariesSorterAllDatasetsTest extends AnyFunSuite {

  private val toyItineraries = generateItineraries(getRoutes("toy"), "Bogota", "Cartagena")

  test("toy: should generate at least one itinerary") {
    assert(toyItineraries.nonEmpty)
  }

  test("toy: optimizeDistance returns sorted, non-empty results of at most 3") {
    val result = ItinerariesSorter.optimizeDistance(toyItineraries)
    assert(result.nonEmpty)
    val distances = result.map(_._2)
    assert(distances == distances.sorted)
    assert(result.length <= 3)
  }

  test("toy: best distance should be 1055 km via Medellin") {
    val result = ItinerariesSorter.optimizeDistance(toyItineraries)
    assert(result.head._2 == 1055)
  }

  test("toy: optimizeTravelTime sorts by total duration") {
    val result = ItinerariesSorter.optimizeTravelTime(toyItineraries)
    val times = result.map(_._2)
    assert(times == times.sorted)
  }

  test("toy: optimizeNumberTransfers sorts by number of transfers") {
    val result = ItinerariesSorter.optimizeNumberTransfers(toyItineraries)
    val transfers = result.map(_._2)
    assert(transfers == transfers.sorted)
  }

  test("toy: optimizeOperatorChanges yields equal minimum operator changes in all results") {
    val result = ItinerariesSorter.optimizeOperatorChanges(toyItineraries)
    assert(result.nonEmpty)
    val changes = result.map(_._2)
    assert(changes.forall(_ == changes.head))
  }

  test("toy: optimizeArrivalTime with limit 20:00 returns non-negative values") {
    val result = ItinerariesSorter.optimizeArrivalTime(toyItineraries, 20, 0)
    assert(result.forall(_._2 >= 0))
  }

  private val smallItineraries = generateItineraries(getRoutes("small"), "Bogota", "Cartagena")

  test("small: should generate at least one itinerary") {
    assert(smallItineraries.nonEmpty)
  }

  test("small: optimizeDistance returns sorted, non-empty results of at most 3") {
    val result = ItinerariesSorter.optimizeDistance(smallItineraries)
    assert(result.nonEmpty)
    val distances = result.map(_._2)
    assert(distances == distances.sorted)
    assert(result.length <= 3)
  }

  test("small: best distance should be 1055 km via Medellin") {
    val result = ItinerariesSorter.optimizeDistance(smallItineraries)
    assert(result.head._2 == 1055)
  }

  test("small: optimizeTravelTime sorts by total duration") {
    val result = ItinerariesSorter.optimizeTravelTime(smallItineraries)
    val times = result.map(_._2)
    assert(times == times.sorted)
  }

  test("small: optimizeNumberTransfers sorts by number of transfers") {
    val result = ItinerariesSorter.optimizeNumberTransfers(smallItineraries)
    val transfers = result.map(_._2)
    assert(transfers == transfers.sorted)
  }

  test("small: optimizeOperatorChanges yields equal minimum operator changes in all results") {
    val result = ItinerariesSorter.optimizeOperatorChanges(smallItineraries)
    assert(result.nonEmpty)
    val changes = result.map(_._2)
    assert(changes.forall(_ == changes.head))
  }

  test("small: optimizeArrivalTime with limit 20:00 returns non-negative values") {
    val result = ItinerariesSorter.optimizeArrivalTime(smallItineraries, 20, 0)
    assert(result.forall(_._2 >= 0))
  }

  private val smallDirectItineraries = generateItineraries(getRoutes("small"), "Bogota", "Villavicencio")

  test("small: direct route Bogota→Villavicencio has 0 transfers") {
    val result = ItinerariesSorter.optimizeNumberTransfers(smallDirectItineraries)
    assert(result.nonEmpty)
    assert(result.head._2 == 0)
  }

  test("small: direct route Bogota→Villavicencio best distance is 120 km") {
    val result = ItinerariesSorter.optimizeDistance(smallDirectItineraries)
    assert(result.head._2 == 120)
  }

  private val mediumItineraries = generateItineraries(getRoutes("medium"), "Bogota", "Cartagena")

  test("medium: should generate at least one itinerary") {
    assert(mediumItineraries.nonEmpty)
  }

  test("medium: optimizeDistance returns sorted, non-empty results of at most 3") {
    val result = ItinerariesSorter.optimizeDistance(mediumItineraries)
    assert(result.nonEmpty)
    val distances = result.map(_._2)
    assert(distances == distances.sorted)
    assert(result.length <= 3)
  }

  test("medium: best distance should be 1055 km via Medellin") {
    val result = ItinerariesSorter.optimizeDistance(mediumItineraries)
    assert(result.head._2 == 1055)
  }

  test("medium: optimizeTravelTime sorts by total duration") {
    val result = ItinerariesSorter.optimizeTravelTime(mediumItineraries)
    val times = result.map(_._2)
    assert(times == times.sorted)
  }

  test("medium: optimizeNumberTransfers sorts by number of transfers") {
    val result = ItinerariesSorter.optimizeNumberTransfers(mediumItineraries)
    val transfers = result.map(_._2)
    assert(transfers == transfers.sorted)
  }

  test("medium: optimizeOperatorChanges yields equal minimum operator changes in all results") {
    val result = ItinerariesSorter.optimizeOperatorChanges(mediumItineraries)
    assert(result.nonEmpty)
    val changes = result.map(_._2)
    assert(changes.forall(_ == changes.head))
  }

  test("medium: optimizeArrivalTime with limit 20:00 returns non-negative values") {
    val result = ItinerariesSorter.optimizeArrivalTime(mediumItineraries, 20, 0)
    assert(result.forall(_._2 >= 0))
  }

  test("medium: more than one itinerary is generated due to richer graph") {
    assert(mediumItineraries.length > 1)
  }

  private val mediumDirectItineraries = generateItineraries(getRoutes("medium"), "Bogota", "Bucaramanga")

  test("medium: direct route Bogota→Bucaramanga has 0 transfers") {
    val result = ItinerariesSorter.optimizeNumberTransfers(mediumDirectItineraries)
    assert(result.nonEmpty)
    assert(result.head._2 == 0)
  }

  test("medium: direct route Bogota→Bucaramanga best distance is 400 km") {
    val result = ItinerariesSorter.optimizeDistance(mediumDirectItineraries)
    assert(result.head._2 == 400)
  }

  private val bigItineraries = generateItineraries(getRoutes("big"), "Bogota", "Cartagena")

  test("big: should generate at least one itinerary") {
    assert(bigItineraries.nonEmpty)
  }

  test("big: optimizeDistance returns sorted, non-empty results of at most 3") {
    val result = ItinerariesSorter.optimizeDistance(bigItineraries)
    assert(result.nonEmpty)
    val distances = result.map(_._2)
    assert(distances == distances.sorted)
    assert(result.length <= 3)
  }

  test("big: best distance should be 1055 km via Medellin") {
    val result = ItinerariesSorter.optimizeDistance(bigItineraries)
    assert(result.head._2 == 1055)
  }

  test("big: optimizeTravelTime sorts by total duration") {
    val result = ItinerariesSorter.optimizeTravelTime(bigItineraries)
    val times = result.map(_._2)
    assert(times == times.sorted)
  }

  test("big: optimizeNumberTransfers sorts by number of transfers") {
    val result = ItinerariesSorter.optimizeNumberTransfers(bigItineraries)
    val transfers = result.map(_._2)
    assert(transfers == transfers.sorted)
  }

  test("big: optimizeOperatorChanges yields equal minimum operator changes in all results") {
    val result = ItinerariesSorter.optimizeOperatorChanges(bigItineraries)
    assert(result.nonEmpty)
    val changes = result.map(_._2)
    assert(changes.forall(_ == changes.head))
  }

  test("big: optimizeArrivalTime with limit 20:00 returns non-negative values") {
    val result = ItinerariesSorter.optimizeArrivalTime(bigItineraries, 20, 0)
    assert(result.forall(_._2 >= 0))
  }

  test("big: generates more itineraries than the toy dataset") {
    assert(bigItineraries.length > toyItineraries.length)
  }

  private val bigDirectItineraries = generateItineraries(getRoutes("big"), "Bogota", "Villavicencio")

  test("big: direct route Bogota→Villavicencio has 0 transfers") {
    val result = ItinerariesSorter.optimizeNumberTransfers(bigDirectItineraries)
    assert(result.nonEmpty)
    assert(result.head._2 == 0)
  }

  test("big: direct route Bogota→Villavicencio best distance is 120 km") {
    val result = ItinerariesSorter.optimizeDistance(bigDirectItineraries)
    assert(result.head._2 == 120)
  }
}