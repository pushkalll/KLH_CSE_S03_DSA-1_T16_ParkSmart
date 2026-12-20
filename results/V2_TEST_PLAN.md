# ParkSmart V2 – Recursive Occupancy Test Plan

Run the program from the repository root:

```bash
javac src/ParkSmart.java
java -cp src ParkSmart
```

| Test | Action | Expected result |
|---|---|---|
| T01 | Start the program | Existing CSV loads 36 parking records |
| T02 | Select option 1 | Recursive occupancy report is displayed |
| T03 | Check Floor 0 | 6 occupied and 6 available |
| T04 | Check Floor 1 | 7 occupied and 5 available |
| T05 | Check Floor 2 | 7 occupied and 5 available |
| T06 | Check all floor totals | 20 occupied and 16 available overall |
| T07 | Compare with V1 | Recursive total matches V1's 20 occupied slots |
| T08 | Enter an invalid menu choice | Program displays an invalid-choice message |
| T09 | Select option 0 | Program exits |

Expected values are based on the existing dataset. Record actual results only after running each test. Do not mark a test as passed without executing it.
