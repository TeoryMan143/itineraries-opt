package services

import scala.annotation.tailrec

def insertionSort[T](list: List[T])(implicit ord: Ordering[T]): List[T] = {

  @tailrec
  def insert(elem: T, sorted: List[T], acc: List[T]): List[T] =
    sorted match {
      case Nil =>
        // insert at the end
        acc.reverse ::: (elem :: Nil)

      case head :: tail =>
        if (ord.lteq(elem, head))
          acc.reverse ::: (elem :: sorted)
        else
          insert(elem, tail, head :: acc)
    }

  @tailrec
  def sort(remaining: List[T], sorted: List[T]): List[T] =
    remaining match {
      case Nil => sorted
      case head :: tail =>
        val newSorted = insert(head, sorted, Nil)
        sort(tail, newSorted)
    }

  sort(list, Nil)
}

