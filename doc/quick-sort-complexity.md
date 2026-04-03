# Complexity Analysis of `quickSort`

## 1. Algorithm Overview

The implementation consists of two mutually recursive functions:

- **`quickSort`**: selects the **head of the list** as pivot and delegates partitioning.
- **`partition`**: tail-recursively walks the tail, moving each element into `less` or `greater`.

---

## 2. Identifying Primitive Operations

### `partition`
```scala
@tailrec
def partition[T](list, pivot, less = Nil, greater = Nil)(implicit ord: Ordering[T]): (List[T], List[T]) =
  list match {
    case Nil => (less, greater)
    case h :: t =>
      if (ord.lt(h, pivot))
        partition(t, pivot, h :: less, greater)
      else
        partition(t, pivot, less, h :: greater)
  }
```

- Visits **every element of the tail exactly once**.
- Each step: one comparison (`ord.lt`) + one cons prepend (`h :: ...`) → **O(1)** work per element.
- Called on a list of length `k` → **T_partition(k) = Θ(k)**.

### `quickSort`
```scala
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
        val (less, greater) = partition(tail, pivot) // O(n-1)
        loop(Right(less) :: Left(pivot) :: Right(greater) :: rest, acc) // 2 sub lists of length ≈ n/2

      case Left(pivot) :: rest =>
        loop(rest, pivot :: acc)
    }

  reverse(loop(List(Right(input)), Nil))
}
```

The **cons operator** `::` on Scala immutable lists is **O(1)** — The operation is performed on every element no it
accumulates to **O(n)**.

---

## 3. Recurrence Relations

Let **n = list.length**.

The head element is a **random pivot**. On average, it splits the tail into two halves of size `n/2 - 1 ≈ n/2` each.

| Sub-task              | Cost   |
|-----------------------|--------|
| `partition(t, pivot)` | Θ(n)   |
| `Right(less)`         | T(n/2) |
| `Right(greater)`      | T(n/2) |

$$T(n) = 2\,T\!\left(\frac{n}{2}\right) + \Theta(n)$$

_**We are considering the average case**_

## 4. Applying the Master Theorem (Average Case)

The Master Theorem applies to recurrences of the form:

$$T(n) = a\,T\!\left(\frac{n}{b}\right) + f(n)$$

For the average-case recurrence $T(n) = 2\,T(n/2) + \Theta(n)$:

| Parameter | Value | Source                                    |
|-----------|-------|-------------------------------------------|
| **a**     | 2     | two subproblems: `less` and `greater`     |
| **b**     | 2     | each subproblem is half the original size |
| **f(n)**  | Θ(n)  | `partition`                               |

$$n^{\log_b a} = n^{\log_2 2} = n^1 = n$$

**Compare $f(n)$ with $n^{\log_b a}$:**

$$f(n) = n$$
$$n^{\log_b a} = n$$

Both are polynomially equal

This is **Case 2** of the Master Theorem:

> *If $f(n) = \Theta(n^{\log_b a})$, then $T(n) = \Theta(n^{\log_b a} \cdot \log n)$.*

$$\Theta(n^{\log_b a} \cdot \log n) = \Theta(n^{\log_2 2} \cdot \log n) = \Theta(n \cdot \log n)$$

$$\boxed{T(n) = \Theta(n \log n)}$$

