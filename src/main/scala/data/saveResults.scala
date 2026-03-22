package data

import java.io.{File, PrintWriter}
import scala.annotation.tailrec

def writeResults(
                  results: List[(Itinerary, Int)],
                  fileName: String
                ): Unit = {

  val dir = new File("src/main/resources/results")
  if (!dir.exists()) dir.mkdirs()

  val writer = new PrintWriter(new File(dir, fileName))

  @tailrec
  def loop(res: List[(Itinerary, Int)]): Unit = {
    res match {
      case Nil => ()

      case (it, value) :: rest =>
        writer.write("========================\n")
        writer.write("Itinerary:\n")
        writer.write(ItineraryOps.toString(it))
        writer.write("\n")
        writer.write(s"Metric: $value\n")
        writer.write("========================\n\n")

        loop(rest)
    }
  }

  try loop(results)
  finally writer.close()
}