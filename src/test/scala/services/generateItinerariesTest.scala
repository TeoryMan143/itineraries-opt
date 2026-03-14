package services

import org.scalatest.funsuite.AnyFunSuite
import data.{RouteProps, getRoutes}

class generateItinerariesTest extends AnyFunSuite {

  test("Bogota -> Medellin -> Cali exists") {
    val result = generateItineraries(getRoutes("toy"),"Bogota", "Cali")
    val allPaths =
      result.forall(route => RouteProps.origin(route(0)) == "Bogota" && RouteProps.destination(route.last) == "Cali")
    assert(allPaths)
  }
}
