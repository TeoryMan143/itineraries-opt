import data.getRoutes
import services.generateItineraries

@main
def main(): Unit = {
  val routes = getRoutes("toy")
  println(generateItineraries(routes, "Bogota", "Medellin"))
}

