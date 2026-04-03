# Complexity Analysis of `minimize`

Let **n** = `itineraries.length`.

---

## Helper Functions

### `filterList` — **O(n)**

Traverses the list once, staking valid elements onto an accumulator.  
Each step is O(1), so the total is **O(n)**.

### `buildTuple`

Applies `metric` to every element once — **O(n)**, `metric` is a function from `ItineraryOps` all of them take constant
time **O(1)**.

### `getSmallest` — **O(n)**

Traverses the list once, comparing each element with the running minimum.  
Each comparison is O(1), so the total is **O(n)**.

---

## `minimize` Step-by-Step

```scala
val itsWithMetric = filterList(buildTuple(itineraries, metric),.
..)
```

- `buildTuple`: **O(n)**
- `filterList`: **O(n)**
- Combined: **O(n)**

Let **k** = `itsWithMetric.length`, where k ≤ n.

```scala
val (_, min) = getSmallest(itsWithMetric)(using orderingBySecond)
```

- **O(k)** ≤ O(n)

```scala
def loop(its: List[(Itinerary, A)], acc:
...): List[(Itinerary, A)] =
...
```

- Traverses `itsWithMetric` once — **O(k)**.
- `acc.length` is **O(acc.size)**: since `acc` grows to at most 3
  elements, this call is bounded by O(3) = **O(1)** per iteration.

---

## Total Complexity

| Step                   | Cost        |
|------------------------|-------------|
| `buildTuple`           | O(n)        |
| `filterList`           | O(n)        |
| `getSmallest`          | O(k) ≤ O(n) |
| `loop` (collect top-3) | O(k) ≤ O(n) |
| **Total**              | **O(n)**    |

All four phases are sequential (no nesting), so costs add rather than
multiply. The overall time complexity of `minimize` is:

> **O(n)**, where n is the length of the input `itineraries` list.
