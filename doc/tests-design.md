# Test Design – ItinerariesOptimizer

## 1. Objective

The purpose of these tests is to validate the correctness of the optimization functions implemented in the
`ItinerariesOptimizer` trait and its two concrete implementations: `ItinerariesTailOptimizer` and
`ItinerariesDnCOptimizer`. These implementations operate over a list of itineraries and return optimal results according
to different metrics such as distance, travel time, transfers, operator changes, and arrival time.

---

## 2. Test Environment

- Datasets: `toy.csv`, `small.csv`, `medium.csv`, `big.csv`
- Implementations under test: `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

---

## 3. Input Data Description

The four datasets contain routes connecting multiple Colombian cities with attributes:

- Origin
- Destination
- Operator
- Distance (km)
- Departure time
- Duration

| Dataset      | Routes | Notes                                                                  |
|--------------|--------|------------------------------------------------------------------------|
| `toy.csv`    | 20     | Baseline dataset                                                       |
| `small.csv`  | 48     | Adds cities like Villavicencio, Tunja, Pereira                         |
| `medium.csv` | 90     | Adds Sincelejo, Quibdo, satellite cities around Medellín and Bogotá    |
| `big.csv`    | 200    | Full graph; all cities from smaller datasets plus additional operators |

From each dataset, valid itineraries from **Bogota to Cartagena** are generated as the primary test route. Additional
direct-route pairs are tested per dataset where a single-leg connection exists.

The expected main routes for Bogota → Cartagena are:

1. Bogotá → Medellín → Cartagena (415 + 640 = **1055 km** — best in all datasets)
2. Bogotá → Cali → Cartagena (460 + 900 = 1360 km — second best in toy)

Each test case is executed against both `ItinerariesTailOptimizer` and `ItinerariesDnCOptimizer` to verify that both
implementations produce equivalent and correct results despite using different internal algorithms (tail-recursive
selection-based minimization vs. quicksort-based divide and conquer).

---

## 4. Test Cases

### toy.csv

#### TC1 – Itinerary Generation

**Description:**
Verify that at least one valid itinerary is generated.

**Input:**
Routes from `toy.csv`, origin = Bogota, destination = Cartagena

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
At least one itinerary exists.

---

#### TC2 – Distance Optimization Sorting

**Description:**
Verify that itineraries are sorted in ascending order by total distance.

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
Distances must be sorted.

---

#### TC3 – Distance Optimization Limit

**Description:**
Verify that at most 3 optimal itineraries are returned.

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
Result size ≤ 3

---

#### TC4 – Correct Minimum Distance

**Description:**
Verify that the best itinerary corresponds to the minimum distance.

**Analysis:**
- Bogotá → Medellín → Cartagena = 415 + 640 = 1055 km
- Bogotá → Cali → Cartagena = 460 + 900 = 1360 km

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
Minimum distance = 1055

---

#### TC5 – Travel Time Sorting

**Description:**
Verify that itineraries are sorted by total travel time.

**Implementations:** `ItinerariesTailOptimizer` (uses selection sort), `ItinerariesDnCOptimizer` (uses quicksort)

**Expected Result:**
Times are sorted in ascending order.

---

#### TC6 – Number of Transfers Sorting

**Description:**
Verify that itineraries are sorted by number of transfers.

**Implementations:** `ItinerariesTailOptimizer` (uses selection sort), `ItinerariesDnCOptimizer` (uses quicksort)

**Expected Result:**
Transfers are sorted.

---

#### TC7 – Operator Changes Minimization

**Description:**
Verify that the function returns itineraries with the minimum number of operator changes.

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
All results have the same (minimum) value.

---

#### TC8 – Arrival Time Constraint

**Description:**
Verify that all returned itineraries satisfy the arrival constraint.

**Input:**
Arrival limit = 20:00

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
All values ≥ 0 (valid waiting time)

---

### small.csv

#### TC9 – Itinerary Generation

**Description:**
Verify that at least one valid itinerary is generated.

**Input:**
Routes from `small.csv`, origin = Bogota, destination = Cartagena

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
At least one itinerary exists.

---

#### TC10 – Distance Optimization Sorting

**Description:**
Verify that itineraries are sorted in ascending order by total distance.

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
Distances must be sorted.

---

#### TC11 – Distance Optimization Limit

**Description:**
Verify that at most 3 optimal itineraries are returned.

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
Result size ≤ 3

---

#### TC12 – Correct Minimum Distance

**Description:**
Verify that the best itinerary corresponds to the minimum distance.

**Analysis:**
- Bogotá → Medellín → Cartagena = 415 + 640 = 1055 km
- No alternative path in `small.csv` undercuts this value.

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
Minimum distance = 1055

---

#### TC13 – Travel Time Sorting

**Description:**
Verify that itineraries are sorted by total travel time.

**Implementations:** `ItinerariesTailOptimizer` (uses selection sort), `ItinerariesDnCOptimizer` (uses quicksort)

**Expected Result:**
Times are sorted in ascending order.

---

#### TC14 – Number of Transfers Sorting

**Description:**
Verify that itineraries are sorted by number of transfers.

**Implementations:** `ItinerariesTailOptimizer` (uses selection sort), `ItinerariesDnCOptimizer` (uses quicksort)

**Expected Result:**
Transfers are sorted.

---

#### TC15 – Operator Changes Minimization

**Description:**
Verify that the function returns itineraries with the minimum number of operator changes.

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
All results have the same (minimum) value.

---

#### TC16 – Arrival Time Constraint

**Description:**
Verify that all returned itineraries satisfy the arrival constraint.

**Input:**
Arrival limit = 20:00

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
All values ≥ 0 (valid waiting time)

---

#### TC17 – Direct Route Has Zero Transfers

**Description:**
Verify that a single-leg route is recognized as having 0 transfers.

**Input:**
Routes from `small.csv`, origin = Bogota, destination = Villavicencio

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
Best result has 0 transfers.

---

#### TC18 – Direct Route Minimum Distance

**Description:**
Verify the minimum distance for a direct single-leg route.

**Input:**
Routes from `small.csv`, origin = Bogota, destination = Villavicencio

**Analysis:**
- Bogotá → Villavicencio = 120 km (direct, only path available)

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
Minimum distance = 120

---

### medium.csv

#### TC19 – Itinerary Generation

**Description:**
Verify that at least one valid itinerary is generated.

**Input:**
Routes from `medium.csv`, origin = Bogota, destination = Cartagena

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
At least one itinerary exists.

---

#### TC20 – Distance Optimization Sorting

**Description:**
Verify that itineraries are sorted in ascending order by total distance.

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
Distances must be sorted.

---

#### TC21 – Distance Optimization Limit

**Description:**
Verify that at most 3 optimal itineraries are returned.

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
Result size ≤ 3

---

#### TC22 – Correct Minimum Distance

**Description:**
Verify that the best itinerary corresponds to the minimum distance.

**Analysis:**
- Bogotá → Medellín → Cartagena = 415 + 640 = 1055 km
- No alternative path in `medium.csv` undercuts this value.

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
Minimum distance = 1055

---

#### TC23 – Travel Time Sorting

**Description:**
Verify that itineraries are sorted by total travel time.

**Implementations:** `ItinerariesTailOptimizer` (uses selection sort), `ItinerariesDnCOptimizer` (uses quicksort)

**Expected Result:**
Times are sorted in ascending order.

---

#### TC24 – Number of Transfers Sorting

**Description:**
Verify that itineraries are sorted by number of transfers.

**Implementations:** `ItinerariesTailOptimizer` (uses selection sort), `ItinerariesDnCOptimizer` (uses quicksort)

**Expected Result:**
Transfers are sorted.

---

#### TC25 – Operator Changes Minimization

**Description:**
Verify that the function returns itineraries with the minimum number of operator changes.

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
All results have the same (minimum) value.

---

#### TC26 – Arrival Time Constraint

**Description:**
Verify that all returned itineraries satisfy the arrival constraint.

**Input:**
Arrival limit = 20:00

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
All values ≥ 0 (valid waiting time)

---

#### TC27 – Richer Graph Produces Multiple Itineraries

**Description:**
Verify that the larger graph in `medium.csv` produces more than one itinerary, confirming that multi-hop alternatives
are explored.

**Input:**
Routes from `medium.csv`, origin = Bogota, destination = Cartagena

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
More than one itinerary is generated.

---

#### TC28 – Direct Route Has Zero Transfers

**Description:**
Verify that a single-leg route is recognized as having 0 transfers.

**Input:**
Routes from `medium.csv`, origin = Bogota, destination = Bucaramanga

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
Best result has 0 transfers.

---

#### TC29 – Direct Route Minimum Distance

**Description:**
Verify the minimum distance for a direct single-leg route.

**Input:**
Routes from `medium.csv`, origin = Bogota, destination = Bucaramanga

**Analysis:**
- Bogotá → Bucaramanga = 400 km (direct, shortest available path)

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
Minimum distance = 400

---

### big.csv

#### TC30 – Itinerary Generation

**Description:**
Verify that at least one valid itinerary is generated.

**Input:**
Routes from `big.csv`, origin = Bogota, destination = Cartagena

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
At least one itinerary exists.

---

#### TC31 – Distance Optimization Sorting

**Description:**
Verify that itineraries are sorted in ascending order by total distance.

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
Distances must be sorted.

---

#### TC32 – Distance Optimization Limit

**Description:**
Verify that at most 3 optimal itineraries are returned.

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
Result size ≤ 3

---

#### TC33 – Correct Minimum Distance

**Description:**
Verify that the best itinerary corresponds to the minimum distance.

**Analysis:**
- Bogotá → Medellín → Cartagena = 415 + 640 = 1055 km
- All alternative multi-hop paths through the larger graph (e.g. via Montería or Sincelejo) result in greater total
  distances.

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
Minimum distance = 1055

---

#### TC34 – Travel Time Sorting

**Description:**
Verify that itineraries are sorted by total travel time.

**Implementations:** `ItinerariesTailOptimizer` (uses selection sort), `ItinerariesDnCOptimizer` (uses quicksort)

**Expected Result:**
Times are sorted in ascending order.

---

#### TC35 – Number of Transfers Sorting

**Description:**
Verify that itineraries are sorted by number of transfers.

**Implementations:** `ItinerariesTailOptimizer` (uses selection sort), `ItinerariesDnCOptimizer` (uses quicksort)

**Expected Result:**
Transfers are sorted.

---

#### TC36 – Operator Changes Minimization

**Description:**
Verify that the function returns itineraries with the minimum number of operator changes.

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
All results have the same (minimum) value.

---

#### TC37 – Arrival Time Constraint

**Description:**
Verify that all returned itineraries satisfy the arrival constraint.

**Input:**
Arrival limit = 20:00

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
All values ≥ 0 (valid waiting time)

---

#### TC38 – Scales Beyond toy Dataset

**Description:**
Verify that the bigger graph produces more itineraries than the toy dataset, confirming both optimizers scale with graph
size.

**Input:**
Routes from `big.csv` vs `toy.csv`, same origin = Bogota, destination = Cartagena

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
big itinerary count > toy itinerary count

---

#### TC39 – Direct Route Has Zero Transfers

**Description:**
Verify that a single-leg route is recognized as having 0 transfers.

**Input:**
Routes from `big.csv`, origin = Bogota, destination = Villavicencio

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
Best result has 0 transfers.

---

#### TC40 – Direct Route Minimum Distance

**Description:**
Verify the minimum distance for a direct single-leg route.

**Input:**
Routes from `big.csv`, origin = Bogota, destination = Villavicencio

**Analysis:**
- Bogotá → Villavicencio = 120 km (direct, shortest available path)

**Implementations:** `ItinerariesTailOptimizer`, `ItinerariesDnCOptimizer`

**Expected Result:**
Minimum distance = 120