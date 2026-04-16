package services

import data.getRoutes
import org.scalatest.funsuite.AnyFunSuite

class ItinerariesOptimizerTest extends AnyFunSuite {

  private val tail = new ItinerariesTailOptimizer()
  private val dnc = new ItinerariesDnCOptimizer()

  private val optimizers = List(tail, dnc)

  // ---------------- TOY ----------------

  private val toyItineraries =
    generateItineraries(getRoutes("toy"), "Bogota", "Cartagena")

  test("toy: should generate at least one itinerary") {
    assert(toyItineraries.nonEmpty)
  }

  test("toy: optimizeDistance returns at most 3 minimal results") {
    optimizers.foreach { opt =>
      val result = opt.optimizeDistance(toyItineraries)
      assert(result.nonEmpty)
      assert(result.length <= 3)

      val distances = result.map(_._2)
      assert(distances.forall(_ == distances.head)) // all minimal
    }
  }

  test("toy: best distance should be 1055 km") {
    optimizers.foreach { opt =>
      val result = opt.optimizeDistance(toyItineraries)
      assert(result.head._2 == 1055)
    }
  }

  test("toy: optimizeTravelTime sorts results") {
    optimizers.foreach { opt =>
      val result = opt.optimizeTravelTime(toyItineraries)
      val times = result.map(_._2)
      assert(times == times.sorted)
    }
  }

  test("toy: optimizeNumberTransfers sorts results") {
    optimizers.foreach { opt =>
      val result = opt.optimizeNumberTransfers(toyItineraries)
      val transfers = result.map(_._2)
      assert(transfers == transfers.sorted)
    }
  }

  test("toy: optimizeOperatorChanges returns minimal equal values") {
    optimizers.foreach { opt =>
      val result = opt.optimizeOperatorChanges(toyItineraries)
      val values = result.map(_._2)
      assert(values.forall(_ == values.head))
    }
  }

  test("toy: optimizeArrivalTime returns only valid values") {
    optimizers.foreach { opt =>
      val result = opt.optimizeArrivalTime(toyItineraries, 20, 0)
      assert(result.forall(_._2 >= 0))
    }
  }

  // ---------------- SMALL ----------------

  private val smallItineraries =
    generateItineraries(getRoutes("small"), "Bogota", "Cartagena")

  test("small: should generate itineraries") {
    assert(smallItineraries.nonEmpty)
  }

  test("small: distance optimization is correct") {
    optimizers.foreach { opt =>
      val result = opt.optimizeDistance(smallItineraries)
      assert(result.head._2 == 1055)
      assert(result.length <= 3)
    }
  }

  private val smallDirect =
    generateItineraries(getRoutes("small"), "Bogota", "Villavicencio")

  test("small: direct route has 0 transfers") {
    optimizers.foreach { opt =>
      val result = opt.optimizeNumberTransfers(smallDirect)
      assert(result.head._2 == 0)
    }
  }

  test("small: direct route distance is 120 km") {
    optimizers.foreach { opt =>
      val result = opt.optimizeDistance(smallDirect)
      assert(result.head._2 == 120)
    }
  }

  // ---------------- MEDIUM ----------------

  private val mediumItineraries =
    generateItineraries(getRoutes("medium"), "Bogota", "Cartagena")

  test("medium: multiple itineraries exist") {
    assert(mediumItineraries.length > 1)
  }

  test("medium: distance optimization is correct") {
    optimizers.foreach { opt =>
      val result = opt.optimizeDistance(mediumItineraries)
      assert(result.head._2 == 1055)
    }
  }

  private val mediumDirect =
    generateItineraries(getRoutes("medium"), "Bogota", "Bucaramanga")

  test("medium: direct route has 0 transfers") {
    optimizers.foreach { opt =>
      val result = opt.optimizeNumberTransfers(mediumDirect)
      assert(result.head._2 == 0)
    }
  }

  test("medium: direct route distance is 400 km") {
    optimizers.foreach { opt =>
      val result = opt.optimizeDistance(mediumDirect)
      assert(result.head._2 == 400)
    }
  }

  // ---------------- BIG ----------------

  private val bigItineraries =
    generateItineraries(getRoutes("big"), "Bogota", "Cartagena")

  test("big: generates more itineraries than toy") {
    assert(bigItineraries.length > toyItineraries.length)
  }

  test("big: distance optimization is correct") {
    optimizers.foreach { opt =>
      val result = opt.optimizeDistance(bigItineraries)
      assert(result.head._2 == 1055)
    }
  }

  private val bigDirect =
    generateItineraries(getRoutes("big"), "Bogota", "Villavicencio")

  test("big: direct route has 0 transfers") {
    optimizers.foreach { opt =>
      val result = opt.optimizeNumberTransfers(bigDirect)
      assert(result.head._2 == 0)
    }
  }

  test("big: direct route distance is 120 km") {
    optimizers.foreach { opt =>
      val result = opt.optimizeDistance(bigDirect)
      assert(result.head._2 == 120)
    }
  }
}
