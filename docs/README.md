# ParkSmart – Smart Mall Parking Occupancy System

**Course:** Data Structures and Algorithms – 1 (26SC1203E)  
**Academic year:** 2026–2027  
**Semester:** Term-II  
**Branch / Section:** CSE / S3  
**Team:** T16

## Team members

| S. No. | University ID | Name | Branch |
|---|---|---|---|
| 1 | 2620030176 | Pushkal Sushanth | CSE |
| 2 | 2620030009 | Aaryan Dash | CSE |

**Supervisor:** Dr. Madhavi Karumudi

## Abstract

ParkSmart is a smart mall parking occupancy system designed to make vehicle tracking, slot allocation, occupancy monitoring, and exit gate operations faster and more efficient. The project applies six core Data Structures and Algorithms concepts to manage parking operations effectively. Algorithmic Thinking and Complexity Analysis are used to evaluate operational efficiency. Recursion calculates total occupied parking slots across multiple floors and zones. Difference Arrays track hourly parking occupancy using vehicle entry and exit records. Binary Search enables fast identification and allocation of available slots. Merge Sort and Quick Sort organise parking records based on slot numbers, floors, and availability. Finally, FIFO Queue manages vehicles waiting at mall exit gates and calculates their waiting times.

## Version history

- **Version 1:** Initial occupancy analysis using a hard-coded 3-floor, 36-slot layout.
- **Version 2:** Console-based Java application using the original CSV dataset, with demonstrations of recursion, Difference Array, Binary Search, Merge Sort, Quick Sort and FIFO Queue.

The original V1 snapshot is available in the `v1.0-preserved` branch. V2 development is kept separately in `v2-development`.

## Project structure

```text
ParkSmart/
├── src/
│   └── ParkSmart.java
├── data/
│   ├── parking_slots.csv
│   └── README.md
├── docs/
│   ├── README.md
│   └── V2_IMPLEMENTATION.md
├── results/
│   ├── sample_output.txt
│   └── V2_TEST_PLAN.md
├── reports/
│   ├── project_report.md
│   └── V2_PROGRESS_REPORT.md
└── README.md
```

## Run Version 2

Use Java JDK 8 or later. From the repository root:

```bash
javac src/ParkSmart.java
java -cp src ParkSmart
```

The application reads `data/parking_slots.csv`. Keep the data folder in place when running it.

## Current V2 scope

The application demonstrates the six DSA areas through a menu-driven console program. The original dataset has 36 slots, with 20 initially occupied and 16 available.

**Data note:** The CSV contains current slot status only, not real entry and exit timestamps. The hourly Difference Array option therefore uses generated sample session hours for demonstration. These should not be presented as real parking history.

For implementation details and a manual test checklist, see `docs/V2_IMPLEMENTATION.md` and `results/V2_TEST_PLAN.md`.
