import data.DataSet

@main
def main(): Unit = {
  val data: DataSet = "big"
  (1 to 5).foreach(println)
  for (i <- 1 to 5) {
    println(s"i = $i")
  }
}

