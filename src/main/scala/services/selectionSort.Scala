package services

import scala.annotation.tailrec

def selectionSort[T](input: List[T])(implicit ord: Ordering[T]): List[T] = {

  @tailrec
  def loop(worklist: List[T], acc: List[T]): List[T] =
    worklist match {
      case Nil =>
        reverse(acc)

      case _ =>
        val (min, rest) = extractMin(worklist)
        loop(rest, min :: acc)
    }

  loop(input, Nil)
}


def extractMin[T](list: List[T])(implicit ord: Ordering[T]): (T, List[T]) = {

  @tailrec
  def loop(
            rest: List[T],
            currentMin: T,
            acc: List[T]
          ): (T, List[T]) =
    rest match {

      case Nil =>
        (currentMin, reverse(acc))

      case h :: t =>
        if (ord.lt(h, currentMin))
          loop(t, h, currentMin :: acc)
        else
          loop(t, currentMin, h :: acc)
    }

  list match {
    case h :: t => loop(t, h, Nil)
    case Nil    => throw new IllegalArgumentException("empty list")
  }
}