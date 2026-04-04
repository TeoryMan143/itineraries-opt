# Structural Recurrence Equation for QuickSort

We define a recurrence that characterizes the **result of the algorithm**, not its time cost.

Let $$ QS(l) $$ denote the result of applying `quickSort` to a list $$ l $$.

---

## 1. Recurrence Equation

The function follows a divide-and-conquer structure based on pattern matching over the list.

### Case 1: Empty List

$$
QS([]) = []
$$

---

### Case 2: Singleton List

$$
QS([x]) = [x]
$$

---

### Case 3: Non-empty List

For a list with head (pivot) $$ x $$ and tail $$ xs $$:

Let:

$$
(\text{less}, \text{greater}) = \text{partition}(xs, x)
$$

Then the recurrence is:

$$
QS(x :: xs) = QS(\text{less}) \; ++ \; [x] \; ++ \; QS(\text{greater})
$$

---

## 2. Initial Conditions

The base cases are:

$$
QS([]) = []
$$

$$
QS([x]) = [x]
$$

---

## 3. General Form of the Solution

The general solution follows the recursive decomposition:

$$
QS(l) =
\begin{cases}
[] & \text{if } l = [] \\\\
[x] & \text{if } l = [x] \\\\
QS(\text{less}) \; ++ \; [x] \; ++ \; QS(\text{greater}) & \text{if } l = x :: xs
\end{cases}
$$

where:

- $$ \text{less} = \{ y \in xs \mid y < x \} $$
- $$ \text{greater} = \{ y \in xs \mid y \ge x \} $$

