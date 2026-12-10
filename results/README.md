# results/ – Version 1 Results

| File | Content |
|---|---|
| `sample_output.txt` | Exact console output of `java -cp src ParkSmart` |

## Output explained
| Line in output | Value | How it is obtained |
|---|---|---|
| Total Floors | 3 | `floors` variable |
| Total Wings | 2 | `wings` variable (per floor) |
| Total Zones | 12 | floors × wings × zones = 3 × 2 × 2 |
| Total Parking Slots | 36 | occupied + available |
| Occupied Slots | **20** | count of 1s in the array |
| Available Slots | **16** | count of 0s in the array |
| Occupancy Percentage | 55.56 % (printed as 55.55555555555556 %) | 20 × 100 / 36 |

## Verification by hand
| Floor | Occupied | Available |
|---|---:|---:|
| 0 | 6 | 6 |
| 1 | 7 | 5 |
| 2 | 7 | 5 |
| **Mall** | **20** | **16** |

The program output matches the hand count.

## Complexity summary
| Approach | Time | Space |
|---|---|---|
| Naive (analysis only) | O(n · g) | O(g) |
| Optimised (implemented) | O(n) | O(g) |

For n = 36 and g = 12: naive ≈ 432 slot checks, optimised = 36 slot checks.

## Notes
- The program is deterministic (fixed data), so the output is always the same.
- The 16-digit percentage is the default `double` printing; it can be rounded with `String.format("%.2f", ...)` if a cleaner output is wanted.
- Version 1 does not measure running time in milliseconds; the complexity results are analytical.
