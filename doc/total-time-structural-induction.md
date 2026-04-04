## Total Travel Time of an Itinerary

We prove the correctness of the function `totalDuration` using **structural induction** over the recursive structure of an `Itinerary`.

---

## 1. Problem Definition

An **Itinerary** is a recursive list of routes:

```
Itinerary ::= Nil | Route :: Itinerary
```

The function

```scala
totalDuration(itinerary: Itinerary): Int
```

computes the **total travel time**, defined as:

- the sum of the durations of all routes, and
- the waiting time between consecutive routes.

For an itinerary:

```
[r1, r2, ..., rn]
```

the expected total duration is:

$$\sum_{i=1}^{n} duration(r_i)+ \sum_{i=1}^{n-1} waitingTime(r_i, r_{i+1})
$$

---

## 2. Property to Prove

Let **P(I)** be the statement:

> `totalDuration(I)` correctly computes the total travel time of itinerary $I$.

We prove that **P(I)** holds for all itineraries using structural induction.

---

## 3. Base Case

### Case 1 — Empty itinerary

Let:

```
I = Nil
```

Execution:

```
loop(Nil, 0)
```

matches:

```
case Nil => acc
```

so the function returns:

```
0
```

Correctness:

- No routes exist.
- No durations exist.
- No waiting times exist.

Therefore:

$$
totalDuration(Nil) = 0
$$

The property holds for the empty itinerary.

---

### Case 2 — Single route

Let:

```
I = [r]
```

Execution:

```
case route :: Nil =>
  acc + durationToMinutes(duration(route))
```

Since $acc = 0$, the result is:

$$
duration(r)
$$

Correctness:

- Only one route exists.
- There is no waiting time.

Thus:

$$
totalDuration([r]) = duration(r)
$$

The property holds for a single-route itinerary.

---

## 4. Inductive Hypothesis

Assume that for an arbitrary itinerary:

```
I = r2 :: rest
```

the call

```
loop(I, acc)
```

correctly computes:

$$
acc + totalDuration(I)
$$

That is, all route durations and waiting times in the remaining itinerary are computed correctly.

---

## 5. Inductive Step

We must prove correctness for:

```
r1 :: r2 :: rest
```

### Algorithm Execution

The algorithm performs:

```
dur  = duration(r1)
wait = waitingTime(r1, r2)

loop(r2 :: rest, acc + dur + wait)
```

So it:

1. Adds the duration of the first route.
2. Adds the waiting time between the first two routes.
3. Recursively processes the rest of the itinerary.

---

### Applying the Inductive Hypothesis

By the inductive hypothesis,

```
loop(r2 :: rest, acc + dur + wait)
```

correctly computes:

$$acc + duration(r_1)+ waitingTime(r_1, r_2)+ totalDuration(\text{r}_2 :: \text{rest})
  $$

which equals the total travel time of the complete itinerary.

The property holds for $r_1 :: r_2 :: rest$.

---

## 6. Conclusion

Since:

- the property holds for the base cases (`Nil` and a single route), and
- correctness for a smaller itinerary implies correctness for a larger one,

by **structural induction**, we conclude:

$$
\boxed{
totalDuration(I) \text{ correctly computes the total travel time for all itineraries.}
}
$$

---

## 7. Intuition

The proof works because:

- an itinerary is a recursive structure,
- each recursive step processes one route,
- the accumulator preserves already-correct partial results.

Therefore, the implementation follows exactly the mathematical definition of total travel time.