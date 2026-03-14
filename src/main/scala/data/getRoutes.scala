package data

import scala.io.Source

def getRoutes(dataSet: DataSet): List[Route] = {
  val stream = getClass.getResourceAsStream("/data/toy.csv")
  val lines = Source.fromInputStream(stream).getLines();
  List()
}