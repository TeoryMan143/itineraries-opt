# Complexity Analysis of `generateItineraries`

## 1. Algorithm Overview

The implementation consists of two mutually recursive functions plus one helper:

- **`routesFrom`**: filters the full route list to return only routes departing from a given city — a linear scan.
- **`searchPossible`**: the DFS entry point — checks the base case (origin == destination) or fans out via `dfsRoutes`.
- **`dfsRoutes`**: iterates over candidate routes, skips already-visited cities, recurses into `searchPossible`, and
  concatenates all results.

**Why the Master Theorem does not apply here**

The Master Theorem governs recurrences of the form $T(n) = a\,T(n/b) + f(n)$ — it requires a **fixed branching factor
** $a$ and **equal-sized subproblems** of size $n/b$. In `generateItineraries`, neither condition holds:

- The number of branches at each node equals the number of unvisited outgoing routes, which **varies** across cities and
  shrinks as the visited set grows.
- Subproblems are not fractions of a single input size; they are subgraphs of decreasing reachability.

The correct tool is a **recursion tree analysis** over the graph structure.

---

## 2. Problem Parameters

Let:

| Symbol | Meaning                                                      |
|--------|--------------------------------------------------------------|
| **V**  | Number of distinct cities (vertices)                         |
| **E**  | Total number of routes (directed edges)                      |
| **d**  | Maximum out-degree of any city (max routes leaving one city) |

The algorithm performs a DFS that enumerates **every simple path** from `c1` to `c2` in the directed graph. A path is
*simple* because `visited` prevents re-entering any city.

---

## 3. Identifying Primitive Operations

### `routesFrom`

```scala
@tailrec
def routesFrom(origin: String, routes: List[Route], acc: List[Route] = List()): List[Route] =
  routes match {
    case Nil => acc
    case r :: rest =>
      if (RouteProps.origin(r) == origin) routesFrom(origin, rest, r :: acc)
      else routesFrom(origin, rest, acc)
  }
```

- Scans the **entire** route list regardless of origin.
- One comparison per element → **T_routesFrom = Θ(E)**.

### `dfsRoutes` (one level, excluding recursive calls)

```scala
val currentRoute = searchList.head
val nextCity = RouteProps.destination(searchList.head)
if (visited.contains(nextCity))
... // O(|visited|) ≤ O(V)
else
{
  val newVisited = nextCity :: visited // O(1)
  val newIt = currentRoute :: it..
.
  nextResult ++ restResults // O(|nextResult|)
}
```

- `visited.contains` on a `List` is **O(V)** in the worst case.
- The `++` concatenation is **O(|nextResult|)** — proportional to the number of paths found in that subtree. Across the
  entire call tree this accumulates to **O(V · P)** where P is the total number of paths found, but as shown below this
  is dominated by the enumeration cost itself.
- Per-call overhead (excluding recursion): **O(E + V)** — dominated by `routesFrom`.

---

## 4. Recursion Tree Analysis

### 4.1 Shape of the tree

Each call to `searchPossible(origin, ...)` invokes `routesFrom` (cost **Θ(E)**) and then passes the result to
`dfsRoutes`, which spawns **one recursive call per unvisited outgoing route** from `origin`.

At depth 0 (starting city), there are at most $d$ branches.  
At depth 1 (one hop away), each node has at most $d - 1$ unvisited neighbors (the starting city is already visited).  
At depth $k$, each node has at most $d - k$ unvisited outgoing routes.

The recursion tree therefore has the following structure:

```
depth 0:  1 node          — branches: ≤ d
depth 1:  ≤ d nodes       — branches: ≤ (d-1) each
depth 2:  ≤ d(d-1) nodes  — branches: ≤ (d-2) each
...
depth k:  ≤ d!/(d-k)!     — branches: ≤ (d-k) each
...
depth V:  ≤ d! nodes      (leaves: base case or dead end)
```

Total number of nodes in the recursion tree:

$$N_{nodes} = \sum_{k=0}^{V} \frac{d!}{(d-k)!}$$

More precisely, the number of nodes is bounded by the number of **simple paths** of all lengths in the graph, which in
the worst case (complete directed graph, $d = V - 1$) equals:

$$\sum_{k=0}^{V} \frac{V!}{(V-k)!} = V! \cdot \sum_{k=0}^{V} \frac{1}{k!} < e \cdot V!$$

### 4.2 Cost per node

Every internal node pays **Θ(E)** for the `routesFrom` call.

### 4.3 Total cost

$$T(V, E) = \Theta(E) \times \text{(number of recursion tree nodes)} = \Theta\!\left(E \cdot V!\right)$$

---

## 5. Worst-Case Bound

The **worst case** is a complete directed graph: every city connects to every other city ($E = V(V-1)$, $d = V-1$).
Every simple path exists and must be enumerated.

$$T(V, E) = O(E \cdot V!)$$

Substituting $E = V(V-1)$:

$$T(V) = O\!\left(V(V-1) \cdot V!\right) = O\!\left(V^2 \cdot V!\right)$$

$$\boxed{T(V, E) = O(E \cdot V!)}$$

---

## 6. Recursion Tree Diagram (Concrete Example)

For a complete graph on 4 cities {A, B, C, D}, finding all paths from A to D:

```
searchPossible(A, D)                          cost: Θ(E)
├── try A→B: searchPossible(B, D)             cost: Θ(E)
│   ├── try B→C: searchPossible(C, D)         cost: Θ(E)
│   │   └── try C→D: ✓ PATH [A→B→C→D]
│   ├── try B→D: ✓ PATH [A→B→D]
│   └── try B→A: skipped (A visited)
├── try A→C: searchPossible(C, D)             cost: Θ(E)
│   ├── try C→B: searchPossible(B, D)         cost: Θ(E)
│   │   └── try B→D: ✓ PATH [A→C→B→D]
│   └── try C→D: ✓ PATH [A→C→D]
└── try A→D: ✓ PATH [A→D]
```

Each internal node pays **Θ(E)** for `routesFrom`. With 4 cities and 12 routes, this tree has 9 internal
nodes → $9 \times \Theta(12) = \Theta(108)$, consistent with $O(E \cdot V!) = O(12 \cdot 24) = O(288)$.

---

## 7. Space Complexity

The algorithm is **not** tail-recursive overall (only individual helpers are). The call stack depth is bounded by the
longest simple path, which is at most $V$ frames.

Each frame stores:

- `searchList`: a sublist of routes → **O(E)**
- `visited`: a list of cities → **O(V)**
- `it`: the partial itinerary → **O(V)**

$$S(V, E) = O(V \cdot (E + V)) = O(V \cdot E)$$

In the worst case ($E = O(V^2)$): $S(V) = O(V^3)$.

---

## 8. Summary

| Case                           | Time Complexity | Driving factor                |
|--------------------------------|-----------------|-------------------------------|
| Worst case (complete graph)    | $O(E \cdot V!)$ | All simple paths enumerated   |
| Best case (linear chain A→B→C) | $O(E \cdot V)$  | Single path, no branching     |
| Space                          | $O(V \cdot E)$  | Call stack depth × frame size |

**Why not Master Theorem:** The recurrence has a *variable* branching factor (between 0 and $d - k$ at depth $k$) and
subproblems of *unequal and unpredictable size*. The Master Theorem requires both to be fixed constants. The recursion
tree method is the only appropriate technique here because it can account for the combinatorial explosion in the number
of tree nodes directly.