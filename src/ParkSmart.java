import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

/*
 * ParkSmart V2 - Smart Mall Parking System
 * Run from the project folder:
 * javac src/ParkSmart.java
 * java -cp src ParkSmart
 */
public class ParkSmart {
    private static final int TOTAL_SLOTS = 36;
    private final List<ParkingSlot> slots;
    private final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        new ParkSmart().start();
    }

    private ParkSmart() {
        slots = loadSlots("data/parking_slots.csv");
    }

    private void start() {
        System.out.println("\n==================================");
        System.out.println("          PARKSMART V2");
        System.out.println("     Smart Mall Parking System");
        System.out.println("==================================");
        System.out.println("Loaded " + slots.size() + " parking slots.");

        boolean running = true;
        while (running) {
            System.out.println("\n------------- MENU --------------");
            System.out.println("1. Overall parking occupancy");
            System.out.println("2. Floor-wise occupancy");
            System.out.println("3. Recursive occupancy count");
            System.out.println("4. Hourly occupancy (Difference Array)");
            System.out.println("5. Search and book a slot (Binary Search)");
            System.out.println("6. Sort slots (Merge Sort and Quick Sort)");
            System.out.println("7. Exit-gate queue (FIFO)");
            System.out.println("8. DSA complexity summary");
            System.out.println("9. Release a parking slot");
            System.out.println("0. Exit");

            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1: showOccupancy(); break;
                case 2: showFloorOccupancy(); break;
                case 3: showRecursiveCount(); break;
                case 4: showHourlyOccupancy(); break;
                case 5: searchAndBook(); break;
                case 6: showSorting(); break;
                case 7: showExitQueue(); break;
                case 8: showComplexities(); break;
                case 9: releaseSlot(); break;
                case 0:
                    running = false;
                    System.out.println("Thank you for using ParkSmart.");
                    break;
                default:
                    System.out.println("Please select a valid menu option.");
            }
        }
    }

    // Feature 1: visit each slot once to calculate the mall-wide total.
    private void showOccupancy() {
        int occupied = 0;
        for (ParkingSlot slot : slots) {
            if (slot.occupied) occupied++;
        }
        int available = slots.size() - occupied;
        double percent = slots.isEmpty() ? 0 : occupied * 100.0 / slots.size();

        System.out.println("\n------ PARKING OCCUPANCY ------");
        System.out.println("Total slots     : " + slots.size());
        System.out.println("Occupied slots  : " + occupied);
        System.out.println("Available slots : " + available);
        System.out.printf("Occupancy       : %.2f%%%n", percent);
    }

    private void showFloorOccupancy() {
        System.out.println("\n------ FLOOR-WISE OCCUPANCY ------");
        for (int floor = 0; floor < 3; floor++) {
            int occupied = 0;
            int total = 0;
            for (ParkingSlot slot : slots) {
                if (slot.floor == floor) {
                    total++;
                    if (slot.occupied) occupied++;
                }
            }
            System.out.printf("Floor %d: %d occupied, %d available (out of %d)%n",
                    floor, occupied, total - occupied, total);
        }
    }

    // Feature 2: the recursive method stops when it reaches the end of the list.
    private void showRecursiveCount() {
        int occupied = countOccupiedRecursively(0);
        System.out.println("\nOccupied slots (recursion): " + occupied);
        System.out.println("Available slots            : " + (slots.size() - occupied));
    }

    private int countOccupiedRecursively(int index) {
        if (index == slots.size()) return 0; // Base case
        int current = slots.get(index).occupied ? 1 : 0;
        return current + countOccupiedRecursively(index + 1);
    }

    /*
     * Feature 3: the original CSV has no timestamps. These sample sessions
     * are generated from occupied slots only to demonstrate a Difference
     * Array. They are not real vehicle entry/exit records.
     */
    private void showHourlyOccupancy() {
        int[] difference = new int[25]; // 24 hours plus the end position

        for (ParkingSlot slot : slots) {
            if (slot.occupied) {
                int start = (slot.id * 3) % 12;
                int end = 13 + (slot.id % 10);
                difference[start]++;
                difference[end]--;
            }
        }

        System.out.println("\n------ HOURLY ACTIVE PARKING (SAMPLE) ------");
        int active = 0;
        for (int hour = 0; hour < 24; hour++) {
            active += difference[hour];
            System.out.printf("%02d:00  %d vehicles%n", hour, active);
        }
        System.out.println("Sample hours only; the CSV stores current status, not timestamps.");
    }

    // Feature 4: binary search is performed on a copy sorted by slot ID.
    private void searchAndBook() {
        int id = readInt("Enter slot ID (1-36): ");
        List<ParkingSlot> sorted = new ArrayList<>(slots);
        sorted.sort(Comparator.comparingInt(slot -> slot.id));

        int index = binarySearch(sorted, id);
        if (index == -1) {
            System.out.println("Slot not found.");
            return;
        }

        ParkingSlot slot = sorted.get(index);
        if (slot.occupied) {
            System.out.println("Slot " + id + " is occupied.");
        } else {
            System.out.println("Slot " + id + " is available.");
            System.out.print("Book this slot? (y/n): ");
            if (input.nextLine().trim().equalsIgnoreCase("y")) {
                slot.occupied = true;
                System.out.println("Slot booked for this session.");
            }
        }
    }

    private int binarySearch(List<ParkingSlot> sorted, int target) {
        int low = 0;
        int high = sorted.size() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int id = sorted.get(mid).id;
            if (id == target) return mid;
            if (id < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    // Feature 5: show the two sorting algorithms on separate copies.
    private void showSorting() {
        ParkingSlot[] mergeData = slots.toArray(new ParkingSlot[0]);
        mergeSort(mergeData, 0, mergeData.length - 1);
        System.out.println("\n------ MERGE SORT: SLOT ID ------");
        printSlots(mergeData);

        ParkingSlot[] quickData = slots.toArray(new ParkingSlot[0]);
        quickSort(quickData, 0, quickData.length - 1);
        System.out.println("\n------ QUICK SORT: AVAILABLE FIRST ------");
        printSlots(quickData);
    }

    private void printSlots(ParkingSlot[] data) {
        for (ParkingSlot slot : data) {
            System.out.printf("Slot %2d | Floor %d | Wing %s | Zone %s | %s%n",
                    slot.id, slot.floor, slot.wing, slot.zone,
                    slot.occupied ? "OCCUPIED" : "AVAILABLE");
        }
    }

    private void mergeSort(ParkingSlot[] data, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(data, left, mid);
        mergeSort(data, mid + 1, right);
        merge(data, left, mid, right);
    }

    private void merge(ParkingSlot[] data, int left, int mid, int right) {
        ParkingSlot[] temp = new ParkingSlot[right - left + 1];
        int i = left, j = mid + 1, k = 0;
        while (i <= mid && j <= right) {
            if (data[i].id <= data[j].id) temp[k++] = data[i++];
            else temp[k++] = data[j++];
        }
        while (i <= mid) temp[k++] = data[i++];
        while (j <= right) temp[k++] = data[j++];
        for (int p = 0; p < temp.length; p++) data[left + p] = temp[p];
    }

    private void quickSort(ParkingSlot[] data, int low, int high) {
        if (low < high) {
            int pivot = partition(data, low, high);
            quickSort(data, low, pivot - 1);
            quickSort(data, pivot + 1, high);
        }
    }

    private int partition(ParkingSlot[] data, int low, int high) {
        ParkingSlot pivot = data[high];
        int smaller = low - 1;
        for (int i = low; i < high; i++) {
            if (compareStatus(data[i], pivot) <= 0) {
                smaller++;
                swap(data, smaller, i);
            }
        }
        swap(data, smaller + 1, high);
        return smaller + 1;
    }

    private int compareStatus(ParkingSlot first, ParkingSlot second) {
        int firstStatus = first.occupied ? 1 : 0;
        int secondStatus = second.occupied ? 1 : 0;
        if (firstStatus != secondStatus) return firstStatus - secondStatus;
        return first.id - second.id;
    }

    private void swap(ParkingSlot[] data, int first, int second) {
        ParkingSlot temp = data[first];
        data[first] = data[second];
        data[second] = temp;
    }

    // Feature 6: vehicles leave in the same order in which they joined.
    private void showExitQueue() {
        Queue<String> queue = new ArrayDeque<>();
        queue.add("KA-01-AB-1024");
        queue.add("TS-09-CD-2048");
        queue.add("AP-05-EF-3072");

        System.out.println("\n------ EXIT GATE QUEUE (FIFO) ------");
        int position = 1;
        int waitingMinutes = 0;
        while (!queue.isEmpty()) {
            String vehicle = queue.remove();
            System.out.println(position + ". " + vehicle
                    + " | estimated wait: " + waitingMinutes + " minutes");
            waitingMinutes += 2; // Sample service time for this queue demonstration.
            position++;
        }
        System.out.println("Queue is empty.");
        System.out.println("Waiting times use a sample 2-minute service time per vehicle.");
    }

    private void releaseSlot() {
        int id = readInt("Enter slot ID to release (1-36): ");
        for (ParkingSlot slot : slots) {
            if (slot.id == id) {
                if (!slot.occupied) System.out.println("This slot is already available.");
                else {
                    slot.occupied = false;
                    System.out.println("Slot " + id + " is now available.");
                }
                return;
            }
        }
        System.out.println("Slot not found.");
    }

    private void showComplexities() {
        System.out.println("\n------ COMPLEXITY SUMMARY ------");
        System.out.println("One-pass occupancy : O(n) time, O(1) extra space");
        System.out.println("Recursive count    : O(n) time, O(n) call stack");
        System.out.println("Difference Array   : O(n + h) time, O(h) space");
        System.out.println("Binary Search      : O(log n) time, O(1) space");
        System.out.println("Merge Sort         : O(n log n) time, O(n) extra space");
        System.out.println("Quick Sort         : O(n log n) average, O(n^2) worst time");
        System.out.println("FIFO Queue         : O(1) per add/remove");
        System.out.println("n = slots; h = 24 hourly positions.");
    }

    private List<ParkingSlot> loadSlots(String fileName) {
        List<ParkingSlot> loaded = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            reader.readLine(); // Skip the column headings.
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] values = line.split(",");
                if (values.length != 5) {
                    System.out.println("Skipping invalid row: " + line);
                    continue;
                }
                loaded.add(new ParkingSlot(
                        Integer.parseInt(values[0].trim()),
                        Integer.parseInt(values[1].trim()),
                        values[2].trim(),
                        values[3].trim(),
                        values[4].trim().equalsIgnoreCase("OCCUPIED")));
            }
        } catch (IOException | NumberFormatException error) {
            System.out.println("Could not load " + fileName + ": " + error.getMessage());
            System.out.println("Run the program from the main project folder.");
        }

        if (loaded.size() != TOTAL_SLOTS) {
            System.out.println("Warning: expected 36 slots, loaded " + loaded.size() + ".");
        }
        return loaded;
    }

    private int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException error) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static class ParkingSlot {
        int id;
        int floor;
        String wing;
        String zone;
        boolean occupied;

        ParkingSlot(int id, int floor, String wing, String zone, boolean occupied) {
            this.id = id;
            this.floor = floor;
            this.wing = wing;
            this.zone = zone;
            this.occupied = occupied;
        }
    }
}
