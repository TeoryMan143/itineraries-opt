package services

import org.scalatest.funsuite.AnyFunSuite

class createItinerariesTest extends AnyFunSuite {

  test("Bogota -> Medellin -> Cali exists") {

    val result = generateItineraries("Bogota", "Cali")

    val pathExists =
      result.exists(route => route(0) == List("Bogota", "Medellin")
      )

    assert(pathExists)
  }

}
