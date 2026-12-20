# ParkSmart – Smart Mall Parking System

ParkSmart is a Java console application for a sample mall parking layout. It uses simple parking operations to demonstrate the Data Structures and Algorithms concepts covered in DSA-1.

## Versions

- **V1:** The original program counted occupied and available slots from a hard-coded four-dimensional array.
- **V2:** The program reads the same parking data from CSV and adds examples of recursion, a difference array, binary search, Merge Sort, Quick Sort and a FIFO queue.

The original work is preserved in the `v1.0-preserved` branch. V2 is being developed separately in `v2-development`.

## Features

1. Overall and floor-wise parking occupancy.
2. Recursive occupied-slot count.
3. Hourly occupancy example using a Difference Array.
4. Slot search and booking using Binary Search.
5. Slot organisation using Merge Sort and Quick Sort.
6. Exit-gate processing using a FIFO Queue.
7. Release an occupied slot.
8. A short complexity summary.

## Dataset

The application reads `data/parking_slots.csv`, the same 36-slot dataset from V1:

- 3 floors
- 2 wings per floor
- 2 zones per wing
- 3 slots per zone
- 36 slots in total
- Initial state: 20 occupied and 16 available

The hourly report creates clearly labelled sample session hours for occupied slots. The CSV stores only current slot status; it does not contain actual entry and exit times. These generated hours are only for demonstrating the Difference Array.

## Requirements

- Java JDK 8 or later
- No external libraries

## Run the program

Run these commands from the project folder:

```bash
javac src/ParkSmart.java
java -cp src ParkSmart
```

Keep the `data` folder in the project folder so the program can read the CSV.

## DSA concepts

| Concept | Use in ParkSmart | Complexity |
|---|---|---|
| Algorithmic thinking | Count all occupied slots in one pass | O(n) time, O(1) extra space |
| Recursion | Count occupied slots recursively | O(n) time, O(n) call stack |
| Difference Array | Calculate sample hourly occupancy | O(n + h) time, O(h) space |
| Binary Search | Find a slot by ID | O(log n) time |
| Merge Sort | Sort slots by ID | O(n log n) time |
| Quick Sort | Sort by availability, then ID | O(n log n) average time |
| FIFO Queue | Process vehicles in arrival order | O(1) per add/remove |

Here, n is the number of slots and h is the number of hourly positions (24).

## Current limitations

- This is a small fixed sample dataset, not a live mall feed.
- Booking and release changes last only until the program exits; the CSV is not rewritten.
- Exit-gate vehicle numbers are sample values.
- Hourly session times are generated examples, not real parking history.
- The project is a DSA learning application, not a production parking system.
