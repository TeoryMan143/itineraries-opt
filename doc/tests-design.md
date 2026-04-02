# Test Design – ItinerariesSorter

## 1. Objective

The purpose of these tests is to validate the correctness of the optimization functions implemented in the `ItinerariesSorter` module. These functions operate over a list of itineraries and return optimal results according to different metrics such as distance, travel time, transfers, operator changes, and arrival time.

---

## 2. Test Environment

- Dataset: `toy.csv`

---

## 3. Input Data Description

The dataset `toy.csv` contains 20 routes connecting multiple Colombian cities with attributes:

- Origin
- Destination
- Operator
- Distance (km)
- Departure time
- Duration

From this dataset, valid itineraries from **Bogota to Cartagena** are generated. The expected main routes are:

1. Bogotá → Medellín → Cartagena
2. Bogotá → Cali → Cartagena

---

## 4. Test Cases

### TC1 – Itinerary Generation

**Description:**  
Verify that at least one valid itinerary is generated.

**Input:**  
Routes from `toy.csv`, origin = Bogota, destination = Cartagena

**Expected Result:**  
At least one itinerary exists.


---

### TC2 – Distance Optimization Sorting

**Description:**  
Verify that itineraries are sorted in ascending order by total distance.

**Expected Result:**  
Distances must be sorted.


---

### TC3 – Distance Optimization Limit

**Description:**  
Verify that at most 3 optimal itineraries are returned.

**Expected Result:**  
Result size ≤ 3

---

### TC4 – Correct Minimum Distance

**Description:**  
Verify that the best itinerary corresponds to the minimum distance.

**Analysis:**
- Bogotá → Medellín → Cartagena = 415 + 640 = 1055 km
- Bogotá → Cali → Cartagena = 460 + 900 = 1360 km

**Expected Result:**  
Minimum distance = 1055

---

### TC5 – Travel Time Sorting

**Description:**  
Verify that itineraries are sorted by total travel time.

**Expected Result:**  
Times are sorted in ascending order.

---

### TC6 – Number of Transfers Sorting

**Description:**  
Verify that itineraries are sorted by number of transfers.

**Expected Result:**  
Transfers are sorted.

---

### TC7 – Operator Changes Minimization

**Description:**  
Verify that the function returns itineraries with the minimum number of operator changes.

**Expected Result:**  
All results have the same (minimum) value.

---

### TC8 – Arrival Time Constraint

**Description:**  
Verify that all returned itineraries satisfy the arrival constraint.

**Input:**  
Arrival limit = 20:00

**Expected Result:**  
All values ≥ 0 (valid waiting time)


