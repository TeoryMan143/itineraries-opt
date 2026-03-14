import org.scalatest.funsuite.AnyFunSuite
import services.createItineraries

class createItinerariesTest extends AnyFunSuite {

  test("Bogota -> Medellin -> Cali exists") {

    val result = createItineraries("Bogota", "Cali")

    val pathExists =
      result.exists(route => route(0) == List("Bogota", "Medellin")
      )

    assert(pathExists)
  }

}
