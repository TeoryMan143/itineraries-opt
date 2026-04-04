## Number of Operator Changes in an Itinerary

We prove the correctness of the function `operatorChanges` using **structural induction** over the recursive structure of an `Itinerary`.

---

## 1. Problem Definition

An **Itinerary** is a recursive list of routes:

```
Itinerary ::= Nil | Route :: Itinerary
```

The function

```scala
operatorChanges(itinerary: Itinerary): Int
```

computes the **number of operator changes** during a trip.

An **operator change** occurs whenever two consecutive routes are operated by different transport operators.

For an itinerary

```
[r1, r2, ..., rn]
```

the expected result is

$$
\sum_{i=1}^{n-1}
\begin{cases}
1, & \text{if } operator(r_i) \neq operator(r_{i+1}) \\
0, & \text{otherwise}
\end{cases}
$$

---

## 2. Property to Prove

Let $P(I)$ be the statement:

> `operatorChanges(I)` correctly computes the number of operator changes in itinerary $I$.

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
- No comparisons between operators exist.

Therefore,

$$
operatorChanges(Nil) = 0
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
case _ :: Nil => acc
```

Since the accumulator starts at $0$, the result is

$$
0
$$

Correctness:

- Only one route exists.
- No consecutive routes exist to compare operators.

Thus,

$$
operatorChanges([r]) = 0
$$

The property holds for a single-route itinerary.

---

## 4. Inductive Hypothesis

Assume that for an arbitrary itinerary

```
route2 :: rest
```

the call

```
loop(route2 :: rest, acc)
```

correctly computes

$$
acc + \text{operatorChanges}(route2 :: rest)
$$

That is, all operator changes in the remaining itinerary are counted correctly.

---

## 5. Inductive Step

We must prove correctness for a larger itinerary

```
route1 :: route2 :: rest
```

### Algorithm Execution

The algorithm computes

```
change =
  if(RouteProps.operator(route1) != RouteProps.operator(route2)) 1
  else 0
```

and then performs

```
loop(route2 :: rest, acc + change)
```

This step:

- compares the operators of two consecutive routes,
- adds $1$ if an operator change occurs,
- otherwise adds $0$,
- and recursively processes the remaining itinerary.

---

### Applying the Inductive Hypothesis

By the inductive hypothesis,

```
loop(route2 :: rest, acc + change)
```

correctly computes

$$
acc + change + \text{operatorChanges}(route2 :: rest)
$$

which equals

$$
\text{operatorChanges}(route1 :: route2 :: rest)
$$

since the total number of operator changes equals:

- the change between the first two routes, plus
- all remaining operator changes.

The property holds for $route1 :: route2 :: rest$.

---

## 6. Conclusion

Since:

- the property holds for the base cases (`Nil` and a single route), and
- correctness for a smaller itinerary implies correctness for a larger one,

by **structural induction**, we conclude

$$
operatorChanges(I)
$$

correctly computes the number of operator changes for every itinerary $I$.

---

## 7. Intuition

The algorithm works because:

- each recursive step compares exactly one pair of consecutive routes,
- a change is counted only when operators differ,
- the accumulator stores the correct partial count,
- recursion stops when no further comparisons are possible.

Therefore, the implementation matches the definition:

$$
\text{operator changes} =
\sum_{i=1}^{n-1}
[operator(r_i) \neq operator(r_{i+1})]
$$