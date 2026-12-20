# ParkSmart – Version 2 Progress Report

| Item | Details |
|---|---|
| Course | Data Structures and Algorithms – 1 (26SC1203E) |
| Section / Team | S3 / T16 |
| Team members | Pushkal Sushanth and Aaryan Dash |
| Version | 2 – Recursive Parking Zone Occupancy Calculation |
| Status | Development branch |

## 1. Objective

Implement the second feature from the project abstract: use recursion to calculate occupied parking slots across zones, wings and floors. V1 remains the completed version for the first feature, Parking Occupancy Analysis.

## 2. Work completed in the V2 implementation

| Item | Implementation |
|---|---|
| Existing dataset | Retained 3 floors and 36 parking slots |
| CSV loading | Loads the existing parking records into a four-dimensional array |
| Slot-level recursion | Counts occupied slots in each zone |
| Zone-level recursion | Combines zone counts within each wing |
| Wing-level recursion | Combines wing counts within each floor |
| Floor-level recursion | Combines floor counts for the mall |
| Base cases | Stop each recursive method after its elements are processed |
| Result check | Compares the mall total with V1's 20 occupied slots |

## 3. V2 scope

Only recursion is implemented as the new DSA concept in this version. Difference Array, Binary Search, Merge Sort, Quick Sort and FIFO Queue remain planned for later versions.

## 4. Expected dataset result

The original dataset contains 36 slots: 20 occupied and 16 available. The expected occupied count by floor is 6, 7 and 7 respectively. These values should be confirmed by running the program.

## 5. Testing

The test plan is available in `results/V2_TEST_PLAN.md`. Actual test results and terminal screenshots must be added after the team runs the program locally. Tests are not marked as passed in this report.

## 6. Team reflection

Add a short paragraph in your own words after implementation and testing. Explain how the base cases and recursive calls combine the counts from slots to zones, wings and floors, and note any issues found during testing.
