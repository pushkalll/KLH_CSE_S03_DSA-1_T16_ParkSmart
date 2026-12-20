# ParkSmart – Smart Mall Parking Occupancy System

**Course:** Data Structures and Algorithms – 1 (26SC1203E)  
**Academic Year:** 2026–2027  
**Semester:** Term-II  
**Branch:** CSE  
**Section / Team:** S3 / T16  
**Supervisor:** Dr. Madhavi Karumudi

## Team Members

| S.No. | University ID | Name | Branch |
|---|---|---|---|
| 1 | 2620030176 | Pushkal Sushanth | CSE |
| 2 | 2620030009 | Aaryan Dash | CSE |

## Abstract

ParkSmart is a smart mall parking occupancy system designed to make vehicle tracking, slot allocation, occupancy monitoring, and exit gate operations faster and more efficient. The project applies six core Data Structures and Algorithms concepts to manage parking operations effectively. Algorithmic Thinking and Complexity Analysis are used to evaluate operational efficiency. Recursion calculates total occupied parking slots across multiple floors and zones. Difference Arrays track hourly parking occupancy using vehicle entry and exit records. Binary Search enables fast identification and allocation of available parking slots. Merge Sort and Quick Sort organise parking records based on slot numbers, floors, and availability. Finally, FIFO Queue manages vehicles waiting at mall exit gates and calculates their waiting times.

## Version plan

- **V1 – Parking Occupancy Analysis:** Algorithmic Thinking and Complexity Analysis. Completed.
- **V2 – Recursive Parking Zone Occupancy Calculation:** Recursion. Current development.
- **V3 – Hourly Active Parking Tracking:** Difference Array. Planned.
- **V4 – Fast Parking Slot Search and Allocation:** Binary Search. Planned.
- **V5 – Parking Slot Sorting and Organisation:** Merge Sort and Quick Sort. Planned.
- **V6 – Exit-Gate Queue and Waiting-Time Management:** FIFO Queue. Planned.

Only the concept assigned to the current version is implemented. The remaining concepts are reserved for their respective versions.

## V2 dataset and execution

The original `data/parking_slots.csv` dataset is retained: 3 floors × 2 wings × 2 zones × 3 slots = 36 slots.

Run from the repository root:

```bash
javac src/ParkSmart.java
java -cp src ParkSmart
```

V2 loads the CSV into the four-level mall structure and recursively counts occupied slots at slot, zone, wing and floor levels. The recursive mall total is checked against the V1 result of 20 occupied slots.
