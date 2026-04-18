# Time Complexity Analysis: `insertionSort`

Let **n** = `list.length`.

---

## Helper Functions

### `insert(elem, sorted, acc)` — **O(k)**

Where **k** = `sorted.length` at the time of the call.

The function traverses `sorted` from left to right, moving elements into
`acc` (a reversed prefix) until it finds the correct position for `elem`.

- Each recursive step is O(1): a comparison + a cons.
- In the **worst case** (elem is the largest), all k elements are visited.
- At the insertion point it performs:
    - `acc.reverse` — **O(|acc|)** ≤ O(k)
    - `acc.reverse ::: (elem :: sorted_suffix)` — **O(|acc|)** ≤ O(k)
    - These are O(k) in total, consistent with the traversal cost.

> **`insert` is O(k)**, where k is the length of the sorted prefix passed to it.

---

### `sort(remaining, sorted)` — **O(n²)**

Drives the algorithm by taking one element at a time from `remaining` and
inserting it into `sorted`.

At iteration **i**, `sorted.length` = i, so `insert` costs O(i):

| Iteration | `sorted.length` | `insert` cost |
|-----------|-----------------|---------------|
| 0         | 0               | O(0)          |
| 1         | 1               | O(1)          |
| 2         | 2               | O(2)          |
| …         | …               | …             |
| n−1       | n−1             | O(n−1)        |

Total work across all n iterations:

$$\sum_{i=0}^{n-1} O(i) = O\!\left(\frac{n(n-1)}{2}\right) = \mathbf{O(n^2)}$$

---

## Total Complexity

| Case             | Condition                                                   | Cost      |
|------------------|-------------------------------------------------------------|-----------|
| **Best case**    | Already sorted — `insert` always exits at the first element | **O(n)**  |
| **Average case** | Random order                                                | **O(n²)** |
| **Worst case**   | Reverse sorted — `insert` always traverses the full prefix  | **O(n²)** |

> The overall time complexity of `insertionSort` is **O(n²)**.
