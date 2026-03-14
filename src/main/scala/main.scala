import data.{DataSet, Route, getRoutes}
import services.routesFrom

@main
def main(): Unit = {
  val testRoutes: List[Route] = List(
    List("Bogota", "Medellín", "TransOriente", "415", "06:00", "08:00"),
    List("Bogota", "Medellín", "AndesBus", "415", "08:00", "07:45"),
    List("Bogota", "Cali", "TransOriente", "460", "05:30", "09:00"),
    List("Medellín", "Cali", "TransOriente", "420", "06:30", "08:30"),
    List("Medellín", "Cartagena", "ExpresoReal", "650", "05:00", "11:00"),
    List("Cali", "Cartagena", "AndesBus", "900", "04:00", "14:30"),
    List("Cali", "Cartagena", "TransOriente", "900", "08:00", "14:00"),
    List("Bogota", "Bucaramanga", "AndesBus", "380", "07:00", "07:30"),
    List("Bucaramanga", "Medellín", "TransOriente", "450", "13:00", "07:45"),
    List("Cartagena", "Bucaramanga", "ExpresoReal", "500", "06:00", "09:30")
  )
  println(routesFrom("Bogota", testRoutes))
}

