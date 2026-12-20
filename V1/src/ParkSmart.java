public class ParkSmart {

    public static void main(String[] args) {

        // Mall layout
        int floors = 3;
        int wings = 2;
        int zones = 2;

        // 0 = Available, 1 = Occupied
        int[][][][] parking = {
            {
                {{1, 0, 1}, {0, 1, 0}},
                {{1, 1, 0}, {0, 0, 1}}
            },
            {
                {{1, 1, 1}, {0, 1, 0}},
                {{0, 1, 1}, {1, 0, 0}}
            },
            {
                {{0, 1, 0}, {1, 1, 1}},
                {{1, 0, 0}, {1, 1, 0}}
            }
        };

        int occupied = 0;
        int available = 0;

        // Optimised approach: Visit every slot only once
        for (int f = 0; f < floors; f++) {
            for (int w = 0; w < wings; w++) {
                for (int z = 0; z < zones; z++) {

                    for (int slot : parking[f][w][z]) {

                        if (slot == 1) {
                            occupied++;
                        } else {
                            available++;
                        }

                    }
                }
            }
        }

        // Display report
        System.out.println("===== PARKSMART REPORT =====");

        System.out.println("Total Floors: " + floors);
        System.out.println("Total Wings: " + wings);
        System.out.println("Total Zones: " + (floors * wings * zones));

        System.out.println("Total Parking Slots: " +
                           (occupied + available));

        System.out.println("Occupied Slots: " + occupied);
        System.out.println("Available Slots: " + available);

        System.out.println("Occupancy Percentage: " +
                (occupied * 100.0 / (occupied + available)) + "%");


        // Complexity Analysis
        System.out.println("\n===== COMPLEXITY ANALYSIS =====");

        System.out.println("Naive Approach: O(n * g)");
        System.out.println("Optimised Approach: O(n)");
        System.out.println("Space Complexity: O(g)");

    }
}
