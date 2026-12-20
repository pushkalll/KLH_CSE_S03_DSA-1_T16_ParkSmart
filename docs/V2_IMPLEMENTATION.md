# ParkSmart V2 – Recursive Parking Zone Occupancy Calculation

## Objective

V2 implements only the second feature in the project abstract: **Recursive Parking Zone Occupancy Calculation (Recursion)**.

V1 already covers overall parking occupancy using algorithmic thinking and complexity analysis. V2 uses recursion to calculate occupied slots through the mall hierarchy and checks the result against V1.

## Dataset

The existing `data/parking_slots.csv` is retained without changes.

- 3 floors
- 2 wings per floor
- 2 zones per wing
- 3 slots per zone
- 36 slots in total
- Initial status: 20 occupied and 16 available

The CSV is loaded into a four-dimensional array: `parking[floor][wing][zone][slot]`. A value of 1 represents an occupied slot and 0 represents an available slot.

## Recursive approach

The program uses separate recursive methods for each level:

1. `countSlots()` counts occupied slots in one zone.
2. `countZones()` adds the occupied counts of all zones in a wing.
3. `countWings()` adds the occupied counts of all wings on a floor.
4. `countFloors()` adds the occupied counts of all floors in the mall.

Each method has a base case. The base case returns 0 when all elements at that level have been processed. Otherwise, the method adds the current count to the result of the next recursive call.

The report also displays each floor, wing and zone so the recursive result can be followed through the mall layout.

## Complexity

Let n be the total number of parking slots.

- **Time complexity:** O(n), because every slot is counted once.
- **Auxiliary space:** O(n) in the general case for recursive call-stack usage; the actual depth is limited by the mall hierarchy and slots per zone.

## Run the program

Run from the repository root:

```bash
javac src/ParkSmart.java
java -cp src ParkSmart
```

Choose option 1 to generate the recursive occupancy report and option 0 to exit.

## Test plan

| Test | Action | Expected result |
|---|---|---|
| T01 | Start the program | 36 records are loaded |
| T02 | Generate the report | Floor 0: 6 occupied; Floor 1: 7; Floor 2: 7 |
| T03 | Check each wing and zone | Zone counts add up to their wing and floor totals |
| T04 | Check the mall total | 20 occupied and 16 available |
| T05 | Compare with V1 | Recursive total matches V1's 20 occupied slots |
| T06 | Enter an invalid menu choice | Program displays an invalid-choice message |
| T07 | Exit | Program closes normally |

These are expected results. Record actual results only after running the program and attach a genuine terminal screenshot.

## Scope boundary

Difference Arrays, Binary Search, Merge Sort, Quick Sort and FIFO Queue are not part of V2. They remain planned for later versions, as listed in the abstract.
