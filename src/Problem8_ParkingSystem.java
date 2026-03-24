import java.util.*;

public class Problem8_ParkingSystem {

    static final int SIZE = 10; // parking spots

    static String[] parking = new String[SIZE]; // stores license plates
    static long[] entryTime = new long[SIZE];   // track entry time

    public static void main(String[] args) {

        parkVehicle("ABC123");
        parkVehicle("ABC124");
        parkVehicle("ABC125");

        exitVehicle("ABC123");

        parkVehicle("XYZ999");
    }

    // Hash function
    public static int hash(String plate) {
        return Math.abs(plate.hashCode()) % SIZE;
    }

    // Park vehicle using linear probing
    public static void parkVehicle(String plate) {

        int index = hash(plate);
        int start = index;

        while (parking[index] != null) {
            index = (index + 1) % SIZE;

            if (index == start) {
                System.out.println("Parking Full!");
                return;
            }
        }

        parking[index] = plate;
        entryTime[index] = System.currentTimeMillis();

        System.out.println(plate + " parked at spot " + index);
    }

    // Exit vehicle
    public static void exitVehicle(String plate) {

        for (int i = 0; i < SIZE; i++) {
            if (plate.equals(parking[i])) {

                long duration = (System.currentTimeMillis() - entryTime[i]) / 1000;

                System.out.println(plate + " exited from spot " + i +
                        " | Duration: " + duration + " seconds");

                parking[i] = null;
                return;
            }
        }

        System.out.println("Vehicle not found!");
    }
}