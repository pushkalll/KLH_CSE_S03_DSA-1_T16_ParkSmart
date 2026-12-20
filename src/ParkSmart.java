import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

/*
 * ParkSmart V2 - Recursive Parking Zone Occupancy
 * Run from the project folder:
 * javac src/ParkSmart.java
 * java -cp src ParkSmart
 */
public class ParkSmart {

    private static final int FLOORS = 3;
    private static final int WINGS = 2;
    private static final int ZONES = 2;
    private static final int SLOTS_PER_ZONE = 3;
    private static final int TOTAL_SLOTS = 36;

    public static void main(String[] args) {
        int[][][][] parking = loadParkingData("data/parking_slots.csv");

        if (parking == null) {
            return;
        }

        Scanner input = new Scanner(System.in);
        System.out.println("======================================");
        System.out.println("             PARKSMART V2");
        System.out.println("   Recursive Parking Occupancy Report");
        System.out.println("======================================");
        System.out.println("Dataset loaded: 3 floors, 36 parking slots.");

        int choice;
        do {
            System.out.println("\n------------- MENU --------------");
            System.out.println("1. Generate recursive occupancy report");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            while (!input.hasNextInt()) {
                System.out.print("Please enter 1 or 0: ");
                input.next();
            }
            choice = input.nextInt();

            if (choice == 1) {
                showRecursiveReport(parking);
            } else if (choice == 0) {
                System.out.println("Thank you for using ParkSmart.");
            } else {
                System.out.println("Invalid choice. Please select 1 or 0.");
            }
        } while (choice != 0);

        input.close();
    }

    // Counts the occupied slots in one zone using recursion.
    private static int countSlots(int[] slots, int index) {
        if (index == slots.length) {
            return 0; // Base case: no slots left in this zone.
        }

        return slots[index] + countSlots(slots, index + 1);
    }

    // Adds the occupied counts of all zones in one wing.
    private static int countZones(int[][] zones, int zoneIndex) {
        if (zoneIndex == zones.length) {
            return 0; // Base case: all zones in this wing are processed.
        }

        int currentZone = countSlots(zones[zoneIndex], 0);
        return currentZone + countZones(zones, zoneIndex + 1);
    }

    // Adds the occupied counts of all wings on one floor.
    private static int countWings(int[][][] wings, int wingIndex) {
        if (wingIndex == wings.length) {
            return 0; // Base case: all wings on this floor are processed.
        }

        int currentWing = countZones(wings[wingIndex], 0);
        return currentWing + countWings(wings, wingIndex + 1);
    }

    // Adds the occupied counts of all floors in the mall.
    private static int countFloors(int[][][][] mall, int floorIndex) {
        if (floorIndex == mall.length) {
            return 0; // Base case: all floors are processed.
        }

        int currentFloor = countWings(mall[floorIndex], 0);
        return currentFloor + countFloors(mall, floorIndex + 1);
    }

    private static void showRecursiveReport(int[][][][] parking) {
        System.out.println("\n===== RECURSIVE PARKING OCCUPANCY =====");
        displayFloors(parking, 0);

        int occupied = countFloors(parking, 0);
        int available = TOTAL_SLOTS - occupied;
        double percentage = occupied * 100.0 / TOTAL_SLOTS;

        System.out.println("---------------------------------------");
        System.out.println("Total parking slots : " + TOTAL_SLOTS);
        System.out.println("Occupied slots      : " + occupied);
        System.out.println("Available slots     : " + available);
        System.out.printf("Occupancy           : %.2f%%%n", percentage);
        System.out.println("\nThe recursive total should match V1: 20 occupied slots.");
    }

    // These display methods also move through the mall structure recursively.
    private static void displayFloors(int[][][][] mall, int floorIndex) {
        if (floorIndex == mall.length) {
            return;
        }

        int occupied = countWings(mall[floorIndex], 0);
        System.out.println("\nFloor " + floorIndex + ": " + occupied
                + " occupied, " + (WINGS * ZONES * SLOTS_PER_ZONE - occupied)
                + " available");

        displayWings(mall[floorIndex], 0, floorIndex);
        displayFloors(mall, floorIndex + 1);
    }

    private static void displayWings(int[][][] wings, int wingIndex, int floor) {
        if (wingIndex == wings.length) {
            return;
        }

        int occupied = countZones(wings[wingIndex], 0);
        System.out.println("  Wing " + (wingIndex == 0 ? "A" : "B")
                + ": " + occupied + " occupied");

        displayZones(wings[wingIndex], 0, floor, wingIndex);
        displayWings(wings, wingIndex + 1, floor);
    }

    private static void displayZones(int[][] zones, int zoneIndex,
                                     int floor, int wing) {
        if (zoneIndex == zones.length) {
            return;
        }

        int occupied = countSlots(zones[zoneIndex], 0);
        System.out.println("    Zone Z" + (zoneIndex + 1) + ": "
                + occupied + " occupied, "
                + (SLOTS_PER_ZONE - occupied) + " available");

        displayZones(zones, zoneIndex + 1, floor, wing);
    }

    // Loads the same 36-slot dataset used by the project.
    // 0 = available, 1 = occupied.
    private static int[][][][] loadParkingData(String fileName) {
        int[][][][] parking = new int[FLOORS][WINGS][ZONES][SLOTS_PER_ZONE];
        boolean[][][][] loaded = new boolean[FLOORS][WINGS][ZONES][SLOTS_PER_ZONE];
        int rowCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            reader.readLine(); // Skip CSV headings.
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] values = line.split(",");
                if (values.length != 5) {
                    System.out.println("Invalid CSV row: " + line);
                    return null;
                }

                int slotId = Integer.parseInt(values[0].trim());
                int floor = Integer.parseInt(values[1].trim());
                int wing = values[2].trim().equalsIgnoreCase("A") ? 0 : 1;
                int zone = values[3].trim().equalsIgnoreCase("Z1") ? 0 : 1;
                int slotIndex = (slotId - 1) % SLOTS_PER_ZONE;

                if (floor < 0 || floor >= FLOORS || slotId < 1
                        || slotId > TOTAL_SLOTS || loaded[floor][wing][zone][slotIndex]) {
                    System.out.println("Invalid or duplicate parking slot: " + slotId);
                    return null;
                }

                parking[floor][wing][zone][slotIndex] =
                        values[4].trim().equalsIgnoreCase("OCCUPIED") ? 1 : 0;
                loaded[floor][wing][zone][slotIndex] = true;
                rowCount++;
            }

            if (rowCount != TOTAL_SLOTS) {
                System.out.println("Expected 36 parking records, but found " + rowCount + ".");
                return null;
            }

        } catch (IOException | NumberFormatException error) {
            System.out.println("Could not load " + fileName + ": " + error.getMessage());
            System.out.println("Run the program from the main project folder.");
            return null;
        }

        return parking;
    }
}
