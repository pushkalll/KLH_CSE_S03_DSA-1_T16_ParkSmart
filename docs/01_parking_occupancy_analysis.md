# ParkSmart V2 – Recursive Parking Zone Occupancy Calculation

**DSA concept:** Recursion  
**Source file:** `src/ParkSmart.java`  
**Dataset:** `data/parking_slots.csv`

## 1. Objective

V2 calculates parking occupancy through recursive calls across the mall hierarchy: slots, zones, wings and floors. It retains the V1 dataset and checks the recursive total against the established V1 occupancy count.

## 2. Dataset structure

The CSV contains 36 parking records arranged as:

- 3 floors
- 2 wings per floor
- 2 zones per wing
- 3 slots per zone

Each slot is represented by 1 (occupied) or 0 (available) after the CSV is loaded into `int[][][][] parking`.

## 3. Recursive calculation

The program uses four methods:

| Method | Responsibility |
|---|---|
| `countSlots()` | Counts occupied slots in one zone |
| `countZones()` | Adds zone counts within one wing |
| `countWings()` | Adds wing counts within one floor |
| `countFloors()` | Adds floor counts for the mall |

Each method stops when its index reaches the length of the current array. This is the base case. Otherwise, it adds the current level's count to the result of the next recursive call.

The display methods also use recursion to print floor, wing and zone details.

## 4. Complexity

Let n be the total number of parking slots.

- **Time complexity:** O(n), because each slot is counted once.
- **Auxiliary space:** O(n) in the general case for recursive call-stack usage. The actual maximum depth is bounded by the fixed hierarchy and three slots per zone.

## 5. Expected result from the existing dataset

| Floor | Occupied | Available |
|---|---:|---:|
| 0 | 6 | 6 |
| 1 | 7 | 5 |
| 2 | 7 | 5 |
| **Mall total** | **20** | **16** |

Total slots: 36. Expected occupancy: 55.56%.

These are expected values from the dataset; confirm them by running the program.

## 6. Run

From the repository root:

```bash
javac src/ParkSmart.java
java -cp src ParkSmart
```

Choose option 1 to generate the recursive occupancy report or option 0 to exit.

## 7. Scope

V2 implements recursion only. Difference Array, Binary Search, Merge Sort, Quick Sort and FIFO Queue are planned for V3–V6 and are not part of this implementation.
