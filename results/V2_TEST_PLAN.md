# ParkSmart V2 – Test Plan

Run the application from the repository root:

```bash
javac src/ParkSmart.java
java -cp src ParkSmart
```

| Test | Action | Expected result |
|---|---|---|
| T01 | Select overall occupancy at startup | 36 total, 20 occupied, 16 available |
| T02 | Select floor-wise occupancy | 12 slots on each of 3 floors |
| T03 | Select recursive occupancy | Recursive count is 20 |
| T04 | Select hourly analysis | 24 hourly rows are displayed |
| T05 | Search for slot 2 | Slot is found as available |
| T06 | Book slot 2, then view occupancy | Occupied count increases to 21 |
| T07 | Search for slot 1 | Slot is found as occupied |
| T08 | Display sorted slots | Merge Sort is ascending by ID; Quick Sort places available slots first |
| T09 | Run exit queue | Vehicles are processed in arrival order |
| T10 | Release slot 1, then view occupancy | Occupied count decreases by one |
| T11 | Enter a letter at a numeric prompt | Program asks for a whole number instead of crashing |
| T12 | Enter slot ID 99 | Program reports that the slot was not found |

Record actual results after running each test. Expected results are not proof that the tests have passed.
