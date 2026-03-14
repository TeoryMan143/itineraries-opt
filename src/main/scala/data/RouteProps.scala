package data

object RouteProps {
  def origin(route: Route): String = route(0)
  def destination(route: Route): String = route(1)
  def operator(route: Route): String = route(2)
  def distance(route: Route): Int = route(3).toInt
  def departure(route: Route): String = route(4)
  def duration(route: Route): String = route(5)
}
