## InsertionSort

We prove the correctness of the `insertionSort` algorithm by **structural induction on the input list**. The goal is to show that for any list `input`, the function returns a list that is:

1. **Sorted** according to the given ordering.
2. **A permutation** of the original list.

---

## Lemma 1: Correctness of `insert`

**Claim:** For any element `elem` and any sorted list `sorted`, the call:

$$
\text{insert}(elem, sorted, Nil)
$$

returns a list that is:

1. Sorted.
2. A permutation of `sorted ++ List(elem)`.

### 1. Base Case

#### Case: `sorted = Nil`

From the definition of `insert`:

$$
\text{insert}(elem, Nil, acc) = acc.\text{reverse} ::: (elem :: Nil)
$$

With `acc = Nil`:

$$
= Nil.\text{reverse} ::: (elem :: Nil) = List(elem)
$$

**Conclusion:**
- `List(elem)` is trivially sorted.
- It is a permutation of `Nil ++ List(elem) = List(elem)`.

Base case holds. ✓

---

### 2. Inductive Hypothesis (Lemma 1)

Assume that for any sorted list `tail` of size less than `n`, and for any accumulator `acc` containing elements all less than or equal to `elem`:

$$
\text{insert}(elem, tail, acc)
$$

returns a sorted list that is a permutation of `acc.\text{reverse} ++ tail ++ List(elem)`.

---

### 3. Inductive Step (Lemma 1)

#### Case: `sorted = head :: tail` (of size `n`)

From the definition of `insert`, two sub-cases arise:

---

#### Sub-case A: `elem ≤ head`

$$
\text{insert}(elem, head :: tail, acc) = acc.\text{reverse} ::: (elem :: head :: tail)
$$

**Sorted:** Since all elements in `acc.reverse` are `≤ elem` (by accumulator invariant), `elem ≤ head`, and `head :: tail` is sorted, the result is sorted.

**Permutation:** The result contains exactly the elements of `acc.reverse ++ List(elem) ++ (head :: tail)`, which is a permutation of `acc.reverse ++ (head :: tail) ++ List(elem)`.

Sub-case A holds. ✓

---

#### Sub-case B: `elem > head`

$$
\text{insert}(elem, head :: tail, acc) = \text{insert}(elem, tail, head :: acc)
$$

- `tail` has size `n - 1 < n`, so the **IH applies**.
- The new accumulator is `head :: acc`, where all elements are `≤ elem` (since `head < elem` and `acc` elements were already `≤ elem` by invariant).

By IH:

$$
\text{insert}(elem, tail, head :: acc)
$$

returns a sorted list that is a permutation of:

$$
(head :: acc).\text{reverse} ++ tail ++ List(elem) = acc.\text{reverse} ++ List(head) ++ tail ++ List(elem)
$$

which is a permutation of `acc.reverse ++ (head :: tail) ++ List(elem)`.

Sub-case B holds. ✓

---

**Lemma 1 is proved.** ✓

---

## Lemma 2: Correctness of `sort`

**Claim:** For any list `remaining` and any sorted list `sorted`, the call:

$$
\text{sort}(remaining, sorted)
$$

returns a list that is:

1. Sorted.
2. A permutation of `remaining ++ sorted`.

### 1. Base Case

#### Case: `remaining = Nil`

From the definition of `sort`:

$$
\text{sort}(Nil, sorted) = sorted
$$

**Conclusion:**
- `sorted` is already sorted (precondition).
- It is trivially a permutation of `Nil ++ sorted = sorted`.

Base case holds. ✓

---

### 2. Inductive Hypothesis (Lemma 2)

Assume that for any list `tail` of size less than `n`, and any sorted list `sorted`:

$$
\text{sort}(tail, sorted)
$$

returns a sorted list that is a permutation of `tail ++ sorted`.

---

### 3. Inductive Step (Lemma 2)

#### Case: `remaining = head :: tail` (of size `n`)

From the definition of `sort`:

$$
\text{newSorted} = \text{insert}(head, sorted, Nil)
$$

$$
\text{sort}(head :: tail, sorted) = \text{sort}(tail, \text{newSorted})
$$

**By Lemma 1:**
- `newSorted` is sorted.
- `newSorted` is a permutation of `sorted ++ List(head)`.

**By IH** (since `tail` has size `n - 1 < n`):

$$
\text{sort}(tail, \text{newSorted})
$$

returns a sorted list that is a permutation of:

$$
tail ++ \text{newSorted} = tail ++ sorted ++ List(head)
$$

which is a permutation of `(head :: tail) ++ sorted`.

Inductive step holds. ✓

---

**Lemma 2 is proved.** ✓

---

## Main Theorem

**Claim:** For any list `list`:

$$
\text{insertionSort}(list)
$$

returns a list that is:

1. Sorted.
2. A permutation of `list`.

**Proof:**

The function is defined as:

$$
\text{insertionSort}(list) = \text{sort}(list, Nil)
$$

By **Lemma 2**, with `remaining = list` and `sorted = Nil`:

- The result is sorted.
- The result is a permutation of `list ++ Nil = list`.

The algorithm is correct.