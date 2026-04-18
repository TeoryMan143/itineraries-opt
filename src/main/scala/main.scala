import data.{DataSet, collectCities, loader, writeResults}
import services.{ItinerariesDnCOptimizer, ItinerariesOptimizer, ItinerariesTailOptimizer, generateItineraries}

import scala.annotation.tailrec
import scala.io.StdIn.readLine


@main
def main(): Unit = {
  menu()
}

def menu(): Unit = {
  val routes = loader(askDataSet())
  val cities = collectCities(routes)
  val origin = chooseCity("Choose origin city:", cities)
  val destiny = chooseCity("Choose destiny city:", cities)
  val its = generateItineraries(routes, origin, destiny)

  println(s"${its.length} itineraries generated")

  val opt: ItinerariesOptimizer = askIntInRange("Solve by tail(1) or divide and conquer(2)", 1, 2) match {
    case 1 => ItinerariesTailOptimizer()
    case 2 => ItinerariesDnCOptimizer()
  }

  println(
    """
      |============================
      |      TRAVEL MENU
      |============================
      |1. Order by total travel time
      |2. Order by bus changes
      |3. Optimize total distance
      |4. Optimize operator changes
      |5. Optimize waiting time for a meeting
      |============================
      |Choose an option:
      |""".stripMargin)

  readLine() match {

    case "1" =>
      val totalTimeResults = opt.optimizeTravelTime(its)
      writeResults(totalTimeResults, "SortedByTotalTime.txt")

    case "2" =>
      val busChangesResults = opt.optimizeNumberTransfers(its)
      writeResults(busChangesResults, "SortedByBusTransfers.txt")

    case "3" =>
      val totalDistanceResults = opt.optimizeDistance(its)
      writeResults(totalDistanceResults, "OptimizedTotalDistance.txt")

    case "4" =>
      val operatorChangesResults = opt.optimizeOperatorChanges(its)
      writeResults(operatorChangesResults, "OptimizedByOperatorChanges.txt")

    case "5" =>
      val hour = askIntInRange("Enter hour (0–23):", 0, 23)
      val minutes = askIntInRange("Enter minutes (0-59)", 0, 59)
      val arrivalTimeResults = opt.optimizeArrivalTime(its, hour, minutes)
      writeResults(arrivalTimeResults, "OptimizedByArrivalTime.txt")
    case _ =>
      println("Invalid option.")
  }
}

def askDataSet(): DataSet = {
  println(
    """
      |============================
      |      SELECT DATASET
      |============================
      |1. Toy
      |2. Small
      |3. Medium
      |4. Big
      |============================
      |Choose an option:
      |""".stripMargin)

  askIntInRange("", 1, 4) match {
    case 1 => "toy"
    case 2 => "small"
    case 3 => "medium"
    case 4 => "big"
  }
}

@tailrec
def chooseCity(prompt: String, cities: List[String]): String = {

  println(prompt)
  printCities(cities)

  val input = readLine()


    val idx = input.toInt - 1

    if idx >= 0 && idx < cities.length then
      cities(idx)
    else {
      println("Invalid option")
      chooseCity(prompt, cities)
    }
}

def printCities(cities: List[String]): Unit = {

  @tailrec
  def loop(cs: List[String], index: Int): Unit =
    cs match {
      case Nil => ()
      case c :: rest =>
        println(s"$index. $c")
        loop(rest, index + 1)
    }

  loop(cities, 1)
}

@tailrec
def askIntInRange(prompt: String, min: Int, max: Int): Int = {

  println(prompt)

  val input = readLine()

  if input.nonEmpty && input.forall(_.isDigit) then {
    val value = input.toInt

    if value >= min && value <= max then
      value
    else {
      println(s"Enter a number between $min and $max")
      askIntInRange(prompt, min, max)
    }
  }
  else {
    println("Invalid number")
    askIntInRange(prompt, min, max)
  }
}
