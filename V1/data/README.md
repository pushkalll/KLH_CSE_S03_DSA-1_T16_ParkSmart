# data/ – Dataset for Version 1

## How the data is used
The mall layout is stored **inside the program** as a 4-level array in `src/ParkSmart.java`:

```
parking[floor][wing][zone][slot]      0 = Available, 1 = Occupied
```

| Property | Value |
|---|---|
| Floors | 3 (Floor 0 = Ground, 1, 2) |
| Wings per floor | 2 (A, B) |
| Zones per wing | 2 (Z1, Z2) → 12 zones in total |
| Slots per zone | 3 |
| Total slots (n) | 36 |
| Occupied / Available | 20 / 16 |

## parking_slots.csv
A readable copy of the same 36 slots, one row per slot, in the same order as the array.
**The program does not read this file in Version 1**; it is kept for documentation and can be used as input for later versions (sorting, binary search).

Columns: `slotId,floor,wing,zone,status`

| Column | Meaning |
|---|---|
| slotId | Slot number 1–36, increasing in floor → wing → zone order |
| floor | 0 = Ground floor |
| wing | A or B |
| zone | Z1 or Z2 inside the wing |
| status | OCCUPIED (1) or AVAILABLE (0) |

## Occupancy per zone (from the data)
| Floor | Wing | Zone | Occupied | Available |
|---|---|---|---:|---:|
| 0 | A | Z1 | 2 | 1 |
| 0 | A | Z2 | 1 | 2 |
| 0 | B | Z1 | 2 | 1 |
| 0 | B | Z2 | 1 | 2 |
| 1 | A | Z1 | 3 | 0 |
| 1 | A | Z2 | 1 | 2 |
| 1 | B | Z1 | 2 | 1 |
| 1 | B | Z2 | 1 | 2 |
| 2 | A | Z1 | 1 | 2 |
| 2 | A | Z2 | 3 | 0 |
| 2 | B | Z1 | 1 | 2 |
| 2 | B | Z2 | 2 | 1 |

Per floor: Floor 0 = 6 occupied, Floor 1 = 7, Floor 2 = 7 (each floor has 12 slots).

## Changing the data
To test another mall, edit the numbers in the `parking` array (and `floors`, `wings`, `zones` if the shape changes) and re-run the program.
