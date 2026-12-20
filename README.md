# ParkSmart – Smart Mall Parking Occupancy System

**Course:** Data Structures and Algorithms – 1 (26SC1203E)  
**Academic Year:** 2026–2027  
**Semester:** Term-II  
**Branch:** CSE  
**Section:** S3  
**Team:** T16  
**Supervisor:** Dr. Madhavi Karumudi

## Team Members

| S.No. | University ID | Name | Branch |
|---|---|---|---|
| 1 | 2620030176 | Pushkal Sushanth | CSE |
| 2 | 2620030009 | Aaryan Dash | CSE |

## Project versions

The repository keeps the latest working version at the root. Complete snapshots of each completed version are stored in their own folders.

| Version | Feature | Status |
|---|---|---|
| V1 | Parking Occupancy Analysis – Algorithmic Thinking and Complexity Analysis | Completed |
| V2 | Recursive Parking Zone Occupancy Calculation – Recursion | Current |
| V3 | Hourly Active Parking Tracking – Difference Array | Planned |
| V4 | Fast Parking Slot Search and Allocation – Binary Search | Planned |
| V5 | Parking Slot Sorting and Organisation – Merge Sort and Quick Sort | Planned |
| V6 | Exit-Gate Queue and Waiting-Time Management – FIFO Queue | Planned |

Only the concept assigned to a version is implemented in that version. The remaining concepts are reserved for their respective versions.

## Current version: V2

V2 focuses only on recursive occupancy calculation. It processes parking slots, zones, wings and floors through recursive calls and base cases. The result is checked against the V1 total of 20 occupied slots.

The original dataset is retained: 3 floors, 2 wings per floor, 2 zones per wing and 3 slots per zone (36 slots total).

## Repository layout

```
ParkSmart/
├── V1/                 # Complete V1 snapshot
├── V2/                 # Complete V2 snapshot
├── src/                # Active source code (latest version)
├── data/               # Shared parking dataset
├── docs/               # Active version documentation
├── reports/            # Active version reports
├── results/            # Active version test plans/results
└── README.md
```

The root-level project is the latest version. The V1 and V2 folders preserve the complete files for those versions.

## Run the current version

Run these commands from the project folder:

```bash
javac src/ParkSmart.java
java -cp src ParkSmart
```

The program reads the existing `data/parking_slots.csv` file. It does not modify the dataset.
