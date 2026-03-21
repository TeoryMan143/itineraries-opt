import data.{getRoutes, writeResults}
import services.{ItinerariesSorter, generateItineraries}


@main
def main(): Unit = {
  val routes = getRoutes("big")
  val its = generateItineraries(routes, "Bogota", "Medellin")
  val sortedTime = ItinerariesSorter.optimizeTravelTime(its);
  writeResults(sortedTime, "time.txt")
}

