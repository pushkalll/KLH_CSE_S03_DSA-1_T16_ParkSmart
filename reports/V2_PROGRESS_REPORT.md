# ParkSmart – Version 2 Progress Report

| Item | Details |
|---|---|
| Course | Data Structures and Algorithms – 1 (26SC1203E) |
| Section / Team | S3 / T16 |
| Team members | Pushkal Sushanth and Aaryan Dash |
| Version | 2 – DSA feature expansion |
| Status | Development branch |

## 1. Objective

Build on the V1 parking occupancy counter and demonstrate the DSA concepts from the project abstract using the original 3-floor, 36-slot dataset.

## 2. Features in V2

| Feature | Implementation |
|---|---|
| Occupancy analysis | One-pass count and floor-wise report |
| Recursion | Recursive occupied-slot count |
| Difference Array | Hourly sample occupancy using generated example sessions |
| Binary Search | Search for a slot by ID |
| Merge Sort | Sort slots by ID |
| Quick Sort | Sort by availability and slot ID |
| FIFO Queue | Process sample vehicles in arrival order |

## 3. Dataset

V2 continues to use `data/parking_slots.csv`, which contains the original 36 slots. The initial state is 20 occupied and 16 available.

## 4. Testing

The manual test checklist is in `docs/V2_IMPLEMENTATION.md`. Record actual test results and attach terminal screenshots after running the application locally. Do not mark tests as passed until they have been run.

## 5. Limitations

- Hourly session hours are generated sample values because the original CSV has no timestamps.
- Booking and release changes are not saved after the program exits.
- The exit queue uses sample vehicle numbers.
- This is a classroom DSA demonstration, not a live parking deployment.

## 6. Team reflection

Add a short paragraph in your own words about what the team learned while implementing and testing the algorithms. Mention any bugs found and how they were fixed.
