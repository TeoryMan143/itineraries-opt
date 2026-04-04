## minimize

We prove by **structural induction on the list `itineraries`** that

$$
minimize(itineraries, metric, isValid)
$$

returns the itineraries whose metric value is minimal among all valid ones,
returning at most three results.

---

### Definitions

Let

$$
M(i) = metric(i)
$$

and define the set of valid itineraries:

$$
V = \{(i, M(i)) \mid isValid(M(i))\}
$$

Let

$$
m^* = \min \{ M(i) \mid (i,M(i)) \in V \}
$$

The function must return:

$$
\{(i,M(i)) \in V \mid M(i)=m^*\}
$$

limited to three elements.

---

## Base Case

### Case 1: Empty list

$$
itineraries = Nil
$$

Then

$$
buildTuple(Nil,metric)=Nil
$$

Filtering gives:

$$
itsWithMetric = Nil
$$

Since there are no elements, the recursive loop immediately returns:

$$
loop(Nil, Nil)=Nil
$$

which satisfies the specification.

The property holds for `Nil`.

---

## Inductive Hypothesis

Assume the property holds for a list:

$$
rest
$$

That is,

$$
minimize(rest,metric,isValid)
$$

correctly returns up to three itineraries whose metric equals the minimal valid
metric of `rest`.

---

## Inductive Step

Consider a list:

$$
itineraries = i :: rest
$$

---

### Step 1 — Metric construction

$buildTuple(itineraries,metric)$ produces

$$
[(i,M(i))] \cup buildTuple(rest,metric)
$$

---

### Step 2 — Filtering

$filterList(...)$ keeps only valid elements:

$$
V = \{(i,M(i))\mid isValid(M(i))\}
$$

---

### Step 3 — Minimum computation

$getSmallest(itsWithMetric)$ returns

$$
m^*=\min\{M(j)\mid (j,M(j))\in V\}
$$

because `getSmallest` correctly computes the minimum.

---

### Step 4 — Tail-recursive selection loop

The recursive function $loop(its, acc)$
maintains the invariant:

$$
acc =
\text{all processed elements whose metric equals } m^*
$$

with

$$
|acc| \le 3
$$

---

#### Processing head element

Let

$$
h=(j,M(j))
$$

##### Case 1 — already three results

If

$$
|acc|=3
$$

the function returns `acc`, satisfying the specification.

---

##### Case 2 — minimal metric

If

$$
M(j)=m^*
$$

then

$$
acc' = h :: acc
$$

so the invariant remains true.

---

##### Case 3 — non-minimal metric

If

$$
M(j)\neq m^*
$$

the element is ignored and the invariant is preserved.

---

By the inductive hypothesis, recursive calls over the remaining list preserve
correctness.

---

## Termination

When

$$
its = Nil
$$

the accumulator contains exactly the itineraries with minimal valid metric,
bounded by three elements.

---

## Conclusion

By structural induction on `itineraries`,

$$
minimize(itineraries,metric,isValid)
$$

returns up to three valid itineraries minimizing the metric.

The property holds for all itineraries.
