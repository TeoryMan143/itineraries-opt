## QuickSort

We prove the correctness of the `quickSort` algorithm by **structural induction on the input list**. The goal is to show
that for any list `input`, the function returns a list that is:

1. **Sorted** according to the given ordering.
2. **A permutation** of the original list.

---

## 1. Base Case

### Case: `input = Nil`

The algorithm starts with:

$$
\text{loop}(\text{List}(\text{Right}(Nil)), Nil)
$$

From the definition of `loop`:

- When encountering `Right(Nil)`, it simply skips it:

$$
\text{loop}(Nil, acc) = acc
$$

Thus:

$$
\text{loop}(\text{List}(\text{Right}(Nil)), Nil) = Nil
$$

Finally:

$$
\text{reverse}(Nil) = Nil
$$

### Conclusion:

- The result is `Nil`, which is trivially sorted.
- It is also a permutation of the input (since both are empty).

Base case holds.

---

## 2. Inductive Hypothesis

Assume that for any list `l` of size less than `n`, the function:

$$
\text{quickSort}(l)
$$

returns a list that is:

- Sorted.
- A permutation of `l`.

---

## 3. Inductive Step

### Case: `input = x :: xs` (a list of size `n`)

The algorithm processes:

$$
\text{Right}(x :: xs)
$$

From the definition of `loop`:

- It selects `pivot = x` and `tail = xs`.
- It calls:

$$
(\text{less}, \text{greater}) = \text{partition}(xs, x)
$$

### Properties of `partition`

By definition of `partition`:

- All elements in `less` satisfy:

$$
\forall y \in \text{less}, \quad y < x
$$

- All elements in `greater` satisfy:

$$
\forall y \in \text{greater}, \quad y \ge x
$$

- Also:

$$
\text{less} \cup \text{greater} = xs
$$

Thus, no elements are lost or duplicated.

---

### Recursive Processing

The algorithm continues with:

$$
\text{loop}(\text{Right}(less) :: \text{Left}(x) :: \text{Right}(greater) :: rest, acc)
$$

This simulates:

1. Sorting `less`
2. Adding the pivot `x`
3. Sorting `greater`

By the **inductive hypothesis**:

- `quickSort(less)` returns a sorted permutation of `less`.
- `quickSort(greater)` returns a sorted permutation of `greater`.

---

### Combining Results

After processing:

- All elements of `less` (sorted)
- Then `x`
- Then all elements of `greater` (sorted)

We obtain a list:

$$
\text{sorted}(less) \; ++ \; [x] \; ++ \; \text{sorted}(greater)
$$

### Sortedness

Since:

- Every element in `less` is less than `x`
- Every element in `greater` is greater than or equal to `x`
- Both sublists are sorted

Then the concatenation is sorted:

$$
\forall a \in \text{less}, \forall b \in \text{greater}: \quad a < x \le b
$$

Thus, the full list is sorted.

---

### Permutation Property

- `partition` preserves all elements.
- Recursive calls preserve permutations (by hypothesis).
- Adding the pivot restores the full list.

Thus, the output is a permutation of the input.

---

### Role of `reverse`

The accumulator builds the result in reverse order, so:

$$
\text{reverse}(\text{loop}(...))
$$

restores the correct order without affecting:

- Sortedness
- Permutation

---

## 4. Conclusion

By structural induction:

- **Base case**: holds for the empty list.
- **Inductive step**: holds assuming correctness for smaller lists.

Therefore, for any list `input`:

$$
\text{quickSort}(input)
$$

returns a list that is:

- Sorted according to the ordering.
- A permutation of the original list.

The algorithm is correct.