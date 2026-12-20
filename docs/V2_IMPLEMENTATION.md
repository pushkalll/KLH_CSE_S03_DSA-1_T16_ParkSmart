# ParkSmart V2 – Implementation Notes

## Purpose

V2 builds on the V1 occupancy counter and keeps the original 3-floor, 36-slot dataset. It adds working examples of the DSA topics listed in the project abstract.

## Main changes from V1

- Reads parking records from `data/parking_slots.csv` instead of using only a hard-coded four-dimensional array.
- Adds a simple menu so each operation can be tested separately.
- Shows occupancy for the full mall and for each floor.
- Counts occupied slots recursively, with a base case.
- Uses a Difference Array to calculate hourly sample occupancy.
- Uses Binary Search to find a slot by ID.
- Implements Merge Sort for slot ID order.
- Implements Quick Sort for availability followed by slot ID.
- Uses a FIFO queue to process sample vehicles in arrival order.
- Allows an available slot to be booked and an occupied slot to be released during the current run.

## Note about hourly data

The original CSV has current slot status only. It does not store entry or exit timestamps. V2 therefore creates sample start and end hours for occupied slots to demonstrate the Difference Array. These are generated examples, not actual vehicle records.

## Starting dataset

At startup, the original data should give 36 total slots, 20 occupied and 16 available. Each of the three floors contains 12 slots.

## Complexity

| Operation | Time | Extra space |
|---|---|---|
| One-pass occupancy | O(n) | O(1) |
| Recursive occupancy | O(n) | O(n) call stack |
| Difference Array | O(n + h) | O(h) |
| Binary Search | O(log n) | O(1) |
| Merge Sort | O(n log n) | O(n) |
| Quick Sort | O(n log n) average, O(n²) worst | O(log n) average stack |
| Queue add/remove | O(1) | Depends on queue size |

Here n is the number of slots and h is 24 hourly positions.

## Manual test checklist

Run from the project root:

```bash
javac src/ParkSmart.java
java -cp src ParkSmart
```

1. Choose option 1. Expected initial result: 36 total, 20 occupied and 16 available.
2. Choose option 2. Each floor should show 12 slots.
3. Choose option 3. Recursive count should return 20.
4. Choose option 4. The program should print all 24 hourly positions.
5. Choose option 5 and search for slot 2. It should be available; book it and check occupancy again.
6. Search for slot 1. It should be reported as occupied.
7. Choose option 6. Merge Sort should list IDs in ascending order. Quick Sort should place available slots before occupied slots.
8. Choose option 7. Vehicles should be processed in the order they joined.
9. Choose option 9 and release slot 1. Check occupancy again.
10. Enter letters at a numeric prompt. The program should ask again instead of stopping.
11. Enter slot ID 99. The program should report that the slot was not found.
12. Choose option 0 to exit.

Record actual results and attach terminal screenshots after running the program locally. Expected results are not proof that a test has passed.

## Known limitations

- Run from the repository root so the relative CSV path works.
- Hourly session hours are generated examples, not real event data.
- Booking and release changes are not saved back to the CSV.
- The exit queue uses sample vehicle numbers.
