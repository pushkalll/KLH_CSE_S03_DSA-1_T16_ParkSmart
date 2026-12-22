# ParkSmart V2 – Test Results and Verification

This folder documents the V2 recursive occupancy test plan and the expected values from the existing dataset. No test is marked as passed until the program has been run and the observed result recorded.

## 1. Expected dataset totals

| Measure | Expected value |
|---|---:|
| Floors | 3 |
| Wings per floor | 2 |
| Zones per wing | 2 |
| Slots per zone | 3 |
| Total slots | 36 |
| Occupied slots | 20 |
| Available slots | 16 |
| Occupancy | 55.56% |

## 2. Expected floor breakdown

| Floor | Occupied | Available |
|---|---:|---:|
| 0 | 6 | 6 |
| 1 | 7 | 5 |
| 2 | 7 | 5 |
| **Total** | **20** | **16** |

## 3. Test plan

See `V2_TEST_PLAN.md` for the test cases covering CSV loading, recursive report generation, floor totals, comparison with V1, invalid menu input and program exit.

## 4. Run instructions

Run from the repository root:

```bash
javac src/ParkSmart.java
java -cp src ParkSmart
```

Record actual outcomes only after executing the tests. Add a genuine terminal screenshot if evidence is required. Do not treat the expected values in this file as proof that the program has been executed successfully.
