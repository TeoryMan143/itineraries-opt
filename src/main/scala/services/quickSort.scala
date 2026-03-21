package services

import scala.annotation.tailrec

def quickSort[T](list: List[T])(implicit ord: Ordering[T]): List[T] = {
  list match {
    case Nil => Nil
    case h :: Nil => List(h)
    case pivot :: t => {
      val (less, greater) = partition(t, pivot)
      quickSort(less) ++ (pivot :: quickSort(greater))
    }
  }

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
