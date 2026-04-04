## Number of Bus Changes in an Itinerary

We prove the correctness of the function `busChanges` using **structural induction** over the recursive structure of an
`Itinerary`.

---

## 1. Problem Definition

An **Itinerary** is a recursive list of routes:

```
Itinerary ::= Nil | Route :: Itinerary
```

The function

```scala
busChanges(itinerary: Itinerary): Int
```

computes the **number of bus changes** in an itinerary.

A bus change occurs whenever a traveler moves from one route to the next.  
Therefore:

- an itinerary with $0$ routes has $0$ changes,
- an itinerary with $1$ route has $0$ changes,
- an itinerary with $n$ routes has $n-1$ changes.

---

## 2. Property to Prove

Let $P(I)$ be the statement:

> `busChanges(I)` correctly computes the number of bus changes of itinerary $I$.

We prove that $P(I)$ holds for all itineraries using structural induction.

---

## 3. Base Cases

### Case 1 — Empty itinerary

Let

$$
I = Nil
$$

Execution:

```
loop(Nil, 0)
```

matches:

```
case Nil => acc
```

so the function returns

$$
0
$$

Correctness:

- No routes exist.
- No transitions exist.

Hence,

$$
busChanges(Nil) = 0
$$

The property holds for the empty itinerary.

---

### Case 2 — Single route

Let

$$
I = [r]
$$

Execution:

```
case route :: Nil => acc
```

Since the accumulator starts at $0$, the result is

$$
0
$$

Correctness:

- Only one route exists.
- No bus change occurs.

Thus,

$$
busChanges([r]) = 0
$$

The property holds for a single-route itinerary.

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
acc + \text{numberOfChanges}(rest)
$$

That is, all bus changes in the remaining itinerary are counted correctly.

---

## 5. Inductive Step

We must prove correctness for a larger itinerary

```
route :: rest
```

where `rest` is non-empty.

### Algorithm Execution

The algorithm performs

```
loop(rest, acc + 1)
```

which represents counting one bus change between two consecutive routes.

---

### Applying the Inductive Hypothesis

By the inductive hypothesis,

```
loop(rest, acc + 1)
```

correctly computes

$$
acc + 1 + \text{numberOfChanges}(rest)
$$

which equals

$$
\text{numberOfChanges}(I)
$$

since adding one route at the front introduces exactly one additional transition.

The property holds for $route :: rest$.

---

## 6. Conclusion

Since:

- the property holds for the base cases (`Nil` and a single route), and
- correctness for a smaller itinerary implies correctness for a larger one,

by **structural induction**, we conclude

$$
busChanges(I)
$$

correctly computes the number of bus changes for every itinerary $I$.

---

## 7. Intuition

Each recursive step:

- removes one route from the itinerary,
- counts exactly one transition,
- accumulates the correct total until no further transitions exist.

Therefore,

$$
\text{number of bus changes} = n - 1
$$

for an itinerary with $n$ routes.