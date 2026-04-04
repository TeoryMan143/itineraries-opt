## Total Distance of an Itinerary

We prove the correctness of the function `totalDistance` using **structural induction** over the recursive structure of an `Itinerary`.

---

## 1. Problem Definition

An **Itinerary** is a recursive list of routes:

```
Itinerary ::= Nil | Route :: Itinerary
```

The function

```scala
totalDistance(itinerary: Itinerary): Int
```

computes the **total distance traveled** in an itinerary.

For an itinerary

```
[r1, r2, ..., rn]
```

the expected total distance is

$$
\sum_{i=1}^{n} distance(r_i)
$$

where $distance(r_i)$ is obtained through:

```
RouteProps.distance(route)
```

---

## 2. Property to Prove

Let $P(I)$ be the statement:

> `totalDistance(I)` correctly computes the sum of the distances of all routes in itinerary $I$.

We prove that $P(I)$ holds for all itineraries using structural induction.

---

## 3. Base Case

### Empty itinerary

Let

$$
I = Nil
$$

Execution:

```
loop(Nil, 0)
```

matches

```
case Nil => acc
```

so the function returns

$$
0
$$

Correctness:

- No routes exist.
- The total traveled distance is zero.

Therefore,

$$
totalDistance(Nil) = 0
$$

The property holds for the empty itinerary.

---

## 4. Inductive Hypothesis

Assume that for an arbitrary itinerary

```
rest
```

the call

```
loop(rest, acc)
```

correctly computes

$$
acc + \sum distance(rest)
$$

That is, the recursive call correctly accumulates the total distance of all remaining routes.

---

## 5. Inductive Step

We must prove correctness for a larger itinerary

```
route :: rest
```

### Algorithm Execution

The algorithm performs:

```
loop(rest, acc + RouteProps.distance(route))
```

This step:

- adds the distance of the first route to the accumulator, and
- recursively processes the remaining itinerary.

---

### Applying the Inductive Hypothesis

By the inductive hypothesis,

```
loop(rest, acc + RouteProps.distance(route))
```

correctly computes

$$
acc + distance(route) + \sum distance(rest)
$$

which equals

$$
\sum distance(route :: rest)
$$

since the total distance of the itinerary is the distance of the first route plus the distance of the remaining routes.

The property holds for $route :: rest$.

---

## 6. Conclusion

Since:

- the property holds for the base case (`Nil`), and
- correctness for a smaller itinerary implies correctness for a larger one,

by **structural induction**, we conclude

$$
totalDistance(I)
$$

correctly computes the total traveled distance for every itinerary $I$.

---

## 7. Intuition

The algorithm works because:

- each recursive step processes exactly one route,
- the distance of that route is added once,
- the accumulator stores the correct partial sum.

Therefore, the implementation directly follows the mathematical definition:

$$
\text{total distance} = \sum_{i=1}^{n} distance(r_i)
$$