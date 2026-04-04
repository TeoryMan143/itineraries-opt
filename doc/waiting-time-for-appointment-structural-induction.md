## Waiting Minutes Before an Appointment

We prove the correctness of the function `waitingMinutes` using **structural induction** over the structure of an
`Itinerary`.

---

## 1. Problem Definition

An **Itinerary** is defined recursively as:

```
Itinerary ::= Nil | Route :: Itinerary
```

The function

```scala
waitingMinutes(itinerary: Itinerary, appointment: String): Int
```

computes the number of minutes a traveler waits between:

- the **arrival time of the last route** in the itinerary, and
- a given **appointment time**.

Let:

- $arrival(I)$ be the arrival time of the last route of itinerary $I$,
- $appointmentTime$ be the time converted to minutes.

The expected result is:

$$
waitingMinutes(I, appointment)
=
appointmentTime - arrival(I)
$$

when the itinerary is non-empty.

---

## 2. Property to Prove

Let $P(I)$ be the statement:

> `waitingMinutes(I, appointment)` correctly computes the waiting time between the arrival of itinerary $I$ and the
> appointment time.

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
case Nil => 0
```

so the function returns

$$
0
$$

Correctness:

- No routes exist.
- There is no arrival time.
- Therefore, no waiting time can be computed.

Thus,

$$
waitingMinutes(Nil, appointment) = 0
$$

The property holds for the empty itinerary.

---

## 4. Inductive Hypothesis

Assume that for an arbitrary non-empty itinerary

```
rest
```

the expression

```
rest.last
```

correctly identifies the final route of the itinerary, and

$$
arrival(rest)
$$

correctly represents the arrival time of that last route.

---

## 5. Inductive Step

We must prove correctness for a larger itinerary

```
route :: rest
```

### Algorithm Execution

For any non-empty itinerary, the algorithm executes:

```
val lastRoute = itinerary.last
val arrival = arrivalTime(lastRoute)
val appointmentTime = toMinutes(appointment)

appointmentTime - arrival
```

Two situations arise:

---

### Case 1 — Single route

If

```
I = [route]
```

then:

```
itinerary.last = route
```

and the result computed is

$$
appointmentTime - arrival(route)
$$

which matches the definition of waiting time.

Correct for a single-route itinerary.

---

### Case 2 — Multiple routes

If

```
I = route :: rest
```

then:

- `itinerary.last` returns the last route of the entire itinerary,
- by the inductive hypothesis, the last route is correctly identified,
- `arrivalTime(lastRoute)` correctly computes the final arrival time.

Therefore the function computes

$$
appointmentTime - arrival(I)
$$

which is exactly the desired waiting time.

The property holds for $route :: rest$.

---

## 6. Conclusion

Since:

- the property holds for the base case (`Nil`), and
- correctness for a smaller itinerary guarantees correctness for a larger itinerary,

by **structural induction**, we conclude

$$
waitingMinutes(I, appointment)
$$

correctly computes the waiting time before the appointment for every itinerary $I$.

---

## 7. Intuition

The algorithm works because:

- the waiting time depends only on the **last route**,
- the function directly extracts the final route,
- arrival time is computed once,
- the difference with the appointment time gives the waiting period.

Hence, the implementation follows exactly the mathematical definition:

$$
\text{waiting time} = appointmentTime - arrival(I)
$$