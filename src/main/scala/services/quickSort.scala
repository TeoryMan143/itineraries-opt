package services

import scala.annotation.tailrec

def quickSort[T](input: List[T])(implicit ord: Ordering[T]): List[T] = {
  @tailrec
  def loop(worklist: List[Either[T, List[T]]], acc: List[T]): List[T] =
    worklist match {
      case Nil => acc

      case Right(Nil) :: rest =>
        loop(rest, acc)

      case Right(x :: Nil) :: rest =>
        loop(rest, x :: acc)

      case Right(pivot :: tail) :: rest =>
        val (less, greater) = partition(tail, pivot)
        loop(Right(less) :: Left(pivot) :: Right(greater) :: rest, acc)

      case Left(pivot) :: rest =>
        loop(rest, pivot :: acc)
    }

  reverse(loop(List(Right(input)), Nil))
}

@tailrec
def partition[T](
                  list: List[T],
                  pivot: T,
                  less: List[T] = Nil,
                  greater: List[T] = Nil
                )(implicit ord: Ordering[T]): (List[T], List[T]) = {

  list match {
    case Nil => (less, greater)

    case h :: t =>
      if (ord.lt(h, pivot))
        partition(t, pivot, h :: less, greater)
      else
        partition(t, pivot, less, h :: greater)
  }
}
