# Feature 1 – Parking Occupancy Analysis
**Concept:** Algorithmic Thinking & Complexity Analysis (Time and Space, Big-O)
**Version:** 1 | **Source file:** `src/ParkSmart.java`

## 1. Problem statement
The mall has floors; each floor has wings; each wing has zones; each zone has parking slots.
The system must calculate the total number of **occupied** and **available** slots across all floors, wings and zones, and analyse how efficient the calculation is as the number of slots (and vehicles) grows.

## 2. Input and output
| | Description |
|---|---|
| Input | `int[][][][] parking` – `parking[floor][wing][zone][slot]`, where 0 = Available and 1 = Occupied. Layout: 3 floors × 2 wings × 2 zones × 3 slots = 36 slots |
| Output | Number of floors, wings and zones, total slots, occupied slots, available slots and occupancy percentage, followed by the complexity summary |

## 3. Algorithmic thinking
Let **n** = total number of slots and **g** = number of zones.

### Approach used in the code – Optimised (single pass)
Visit every slot exactly once and update two counters.
```
occupied = 0, available = 0
for each floor f:
    for each wing w:
        for each zone z:
            for each slot in parking[f][w][z]:
                if slot == 1: occupied++
                else:         available++
```
The four nested loops together touch each slot one time, so the work is proportional to n. Only two counters (plus loop variables) are stored.

### Approach it is compared with – Naive (analysis only)
A naive solution would take one zone at a time and scan the **whole mall** again to find that zone's slots:
```
for each zone (g zones):
    scan all n slots, count those that belong to this zone
```
Every zone triggers a full scan of all slots, so the work is n × g. The naive method is **not implemented** in Version 1; it is analysed on paper to show why the single pass is better.

## 4. Complexity analysis
| Approach | Time | Space | Reason |
|---|---|---|---|
| Naive | O(n · g) | O(g) | one full scan of n slots for each of g zones |
| Optimised (implemented) | **O(n)** | **O(g)** (O(1) for the two overall counters) | each slot is visited once |

Example with the sample data (n = 36, g = 12): the naive method would examine about 36 × 12 = 432 slot checks; the single pass examines 36.

### Effect of more vehicles
Every slot is checked whether it holds a vehicle or not, so running time depends on the **number of slots**, not on how many vehicles are parked. Adding vehicles to a fixed-size mall does not make the single pass slower; making the mall bigger does, and it grows linearly.

### Identifying the inefficient operation
The repeated full scan per zone is the inefficient operation. It is removed by counting all zones in the same single pass.

## 5. Verification
Hand count of the data (see `data/README.md`): Floor 0 has 6 occupied, Floor 1 has 7, Floor 2 has 7 → 20 occupied, 16 available, 36 total (55.56 %). The program prints exactly these values (`results/sample_output.txt`).

## 6. Limitations (Version 1)
- Data is hard-coded in the program; there is no file input or live feed.
- Only mall-wide totals are printed (no per-floor or per-zone report).
- The naive method and timing measurements are not implemented, so the complexity comparison is theoretical.
- Recursion (Feature 2) is not used here; it will replace the nested loops in Version 2.

## 7. How to run
```
javac src/ParkSmart.java
java -cp src ParkSmart
```
