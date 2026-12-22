# ParkSmart – Version 2 Project Report

| Item | Details |
|---|---|
| Course | Data Structures and Algorithms – 1 (26SC1203E) |
| Academic year / term | 2026–2027 / Term-II |
| Section / Team | S3 / T16 |
| Team members | Pushkal Sushanth and Aaryan Dash |
| Supervisor | Dr. Madhavi Karumudi |
| Version | V2 – Recursive Parking Zone Occupancy Calculation |
| DSA concept | Recursion |

## 1. Objective

V2 implements recursive calculation of occupied parking slots across the mall's floors, wings and zones. It builds on the existing V1 dataset and compares the recursive mall total with the V1 occupancy count.

## 2. Dataset

The program reads `data/parking_slots.csv` and loads 36 parking records into a four-dimensional array.

- 3 floors
- 2 wings per floor
- 2 zones per wing
- 3 slots per zone
- 1 represents occupied; 0 represents available

## 3. Implementation

The implementation in `src/ParkSmart.java` uses recursive methods at each level of the hierarchy:

- `countSlots()` counts occupied slots in a zone.
- `countZones()` combines zone totals within a wing.
- `countWings()` combines wing totals within a floor.
- `countFloors()` combines floor totals for the mall.

Each method has a base case that returns zero after all elements at its level have been processed. The program also recursively displays floor, wing and zone occupancy.

## 4. Expected results

| Measure | Expected value |
|---|---:|
| Total slots | 36 |
| Occupied slots | 20 |
| Available slots | 16 |
| Occupancy | 55.56% |

Expected occupied counts by floor are 6, 7 and 7. These values are derived from the existing dataset and must be confirmed by running the program.

## 5. Complexity analysis

Let n be the total number of parking slots.

- **Time:** O(n), as each slot is counted once.
- **Auxiliary space:** O(n) in the general case due to recursive call-stack usage; actual depth is bounded by the fixed data hierarchy.

## 6. Testing

The test cases and expected outcomes are documented in `results/V2_TEST_PLAN.md`. Actual outcomes have not been claimed as passed here. Run the tests and record the observed results before submission.

## 7. Run instructions

From the repository root:

```bash
javac src/ParkSmart.java
java -cp src ParkSmart
```

Select option 1 to generate the report and option 0 to exit.

## 8. Reflection and evidence

After running the program, the team should add a brief reflection in its own words about the recursive base cases, how counts are combined across levels, and any issues found during testing. Attach an authentic terminal screenshot of the actual run if required for submission.

## 9. Future scope

V2 is limited to recursion. The remaining planned features are V3 (Difference Array), V4 (Binary Search), V5 (Merge Sort and Quick Sort), and V6 (FIFO Queue).
