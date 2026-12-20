# ParkSmart – Version 1 Progress Report

| | |
|---|---|
| **Course** | Data Structures and Algorithms – 1 (26SC1203E), A.Y. 2026–2027, Term-II |
| **Section / Team** | S3 / T21 |
| **Team members** | Pushkal Sushanth (2620030176), Aaryan Dash (2620030009) – CSE |
| **Supervisor** | Dr. Madhavi Karumudi |
| **Version** | 1 – Feature 1: Parking Occupancy Analysis |
| **Date** | [DD-MM-YYYY] |
| **Commit** | [short hash of the Version 1 commit] |

## 1. Objective of this version
Implement the first abstract feature: calculate the total occupied and available parking slots across floors, wings and zones, and analyse the efficiency of the operation using time and space complexity (Big-O).

## 2. Work completed
| Item | Status |
|---|---|
| Java program `src/ParkSmart.java` | Done |
| Mall layout as `parking[floor][wing][zone][slot]` (3 × 2 × 2 × 3 = 36 slots) | Done |
| Single-pass counting of occupied and available slots | Done |
| Report: floors, wings, zones, total / occupied / available slots, occupancy % | Done |
| Complexity analysis: naive O(n·g) vs optimised O(n), space O(g) | Done (analytical) |
| Documentation (`docs/`), data description (`data/`), results (`results/`) | Done |

## 3. Implementation summary
- The layout is a four-level array; 0 means available and 1 means occupied.
- Four nested loops visit every slot **once** and increase either the `occupied` or the `available` counter.
- The program prints the report and the complexity summary.

## 4. Results
| Measure | Value |
|---|---|
| Floors / Wings per floor / Zones in total | 3 / 2 / 12 |
| Total slots | 36 |
| Occupied | 20 |
| Available | 16 |
| Occupancy | 55.56 % |

The values match a hand count of the data (Floor 0: 6, Floor 1: 7, Floor 2: 7 occupied). Full output: `results/sample_output.txt`.

## 5. Complexity summary
| Approach | Time | Space |
|---|---|---|
| Naive – rescan all slots for every zone | O(n · g) | O(g) |
| Optimised – one pass (implemented) | O(n) | O(g) |

With n = 36 and g = 12, the naive approach would need about 432 checks and the optimised one needs 36. Running time depends on the number of slots, not on the number of parked vehicles.

## 6. Testing
| Test | Result |
|---|---|
| Program compiles and runs | Passed |
| Occupied + available = total slots (20 + 16 = 36) | Passed |
| Output equals hand count from the data table | Passed |

## 7. Limitations
- Data is hard-coded; no file input.
- Only mall-wide totals are printed.
- Naive method and millisecond timing are not implemented, so the comparison is theoretical.

## 8. Challenges and learnings
- [Team: write 2–3 lines in your own words, e.g. fixing the 4-level array declaration `int[][][][]`, and understanding why one pass is O(n) while a scan per zone is O(n·g).]

## 9. Next version (Version 2)
Feature 2 – Recursive Parking Zone Occupancy Calculation (Recursion): process floors, wings and zones with base cases and recursive calls and combine their occupancy counts. The result will be checked against the Version 1 total of 20 occupied slots.

## 10. Screenshot to attach
Terminal screenshot of the program output (matches `results/sample_output.txt`).
