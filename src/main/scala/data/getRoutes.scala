package data

import scala.annotation.tailrec
import scala.io.Source

def getRoutes(dataSet: DataSet): List[Route] = {
  val stream = getClass.getResourceAsStream("/data/"+dataSet+".csv")
  val lines = Source.fromInputStream(stream).getLines().drop(1)
  buildRoutes(lines, List())
}

@tailrec
def buildRoutes(it: Iterator[String], myList: List[Route]):List[Route] = {
  if(!it.hasNext) myList
  else buildRoutes(it, it.next().split(",").toList::myList)
}