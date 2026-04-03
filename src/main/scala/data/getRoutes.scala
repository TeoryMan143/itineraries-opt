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

def collectCities(routes: List[Route]): List[String] = {

  @tailrec
  def loop(rs: List[Route], acc: List[String]): List[String] =
    rs match {
      case Nil => acc

      case r :: rest =>
        val o = RouteProps.origin(r)
        val d = RouteProps.destination(r)

        val acc1 =
          if acc.contains(o) then acc else o :: acc

        val acc2 =
          if acc1.contains(d) then acc1 else d :: acc1

        loop(rest, acc2)
    }

  loop(routes, Nil).reverse
}