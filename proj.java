import java.util.Scanner;

public class proj {
    static Scanner sc = new Scanner(System.in);
    static final int TotalRooms = 10;
    static final int Price = 2000;
    static String[] Names = new String[TotalRooms];
    static boolean[] booked = new boolean[TotalRooms];
    static int[] Days = new int[TotalRooms];
    static int[] Bill = new int[TotalRooms];

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n****************************************************************");
            System.out.println("                 HOTEL MANAGEMENT SYSTEM                 ");
            System.out.println("****************************************************************");
            System.out.println("           | Room Price: INR " + Price + " per day |           ");
            System.out.println("----------------------------------------------------------------");
            System.out.println("Main Menu:");
            System.out.println("  1. Check Room Availability");
            System.out.println("  2. Book a Room");
            System.out.println("  3. View Customer Details");
            System.out.println("  4. Checkout (Generate Bill)");
            System.out.println("  5. Exit Application");
            System.out.println("----------------------------------------------------------------");
            System.out.print("Enter your choice (1-5): ");

            int choice = -1;
            try {
                choice = sc.nextInt();
            } catch (java.util.InputMismatchException e) {
                System.out.println("\n>>> Invalid input. Please enter a number.");
                sc.nextLine();
                continue;
            }
            sc.nextLine();

            switch (choice) {
                case 1:
                    CheckAvailability();
                    break;
                case 2:
                    BookRoom();
                    break;
                case 3:
                    CustomerDetails();
                    break;
                case 4:
                    Checkout();
                    break;
                case 5:
                    System.out.println("\n****************************************************************");
                    System.out.println("Exiting System. Thank you for using Hotel Management.");
                    System.out.println("****************************************************************");
                    return;
                default:
                    System.out.println("\n>>> Invalid choice (" + choice + "). Please select an option from 1 to 5.");
                    break;
            }
        }
    }

    static void CheckAvailability() {
        System.out.println("\n****************************************************************");
        System.out.println("                      ROOM AVAILABILITY STATUS                    ");
        System.out.println("****************************************************************");
        System.out.println(String.format("| %-10s | %-15s |", "Room No.", "Status"));
        System.out.println("--------------------------------");
        int availableCount = 0;
        for (int i = 0; i < TotalRooms; i++) {
            String status = booked[i] ? "Booked" : "Available";
            System.out.println(String.format("| %-10d | %-15s |", (i + 1), status));
            if (!booked[i]) {
                availableCount++;
            }
        }
        System.out.println("--------------------------------");
        System.out.println("Summary: " + TotalRooms + " total rooms, " + availableCount + " available.");
        System.out.println("****************************************************************\n");
    }

    static void BookRoom() {
        System.out.println("\n--- ROOM BOOKING ---");
        System.out.print("Enter Room number (1 to " + TotalRooms + ") for booking: ");
        int num = -1;

        try {
            num = sc.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("\n>>> Booking Failed: Invalid input. Please enter a valid room number.");
            sc.nextLine();
            return;
        }
        sc.nextLine();

        if (num >= 1 && num <= TotalRooms) {
            if (booked[num - 1]) {
                System.out.println("\n>>> Booking Failed: Room " + num + " is already booked.");
                return;
            } else {
                System.out.print("Enter customer's full name: ");
                Names[num - 1] = sc.nextLine();

                System.out.print("Enter number of days to stay: ");
                int days = -1;
                try {
                    days = sc.nextInt();
                } catch (java.util.InputMismatchException e) {
                    System.out.println("\n>>> Booking Failed: Invalid input for days. Booking cancelled.");
                    Names[num - 1] = null;
                    sc.nextLine();
                    return;
                }
                sc.nextLine();

                if (days <= 0) {
                    System.out.println("\n>>> Booking Failed: Days must be a positive number. Booking cancelled.");
                    return;
                }

                Days[num - 1] = days;
                Bill[num - 1] = days * Price;
                booked[num - 1] = true;

                System.out.println("\n************************************************");
                System.out.println("SUCCESS! Room " + num + " booked for " + Names[num - 1] + ".");
                System.out.println(String.format("Estimated Total Bill: INR %,d (for %d days at INR %,d/day)",
                        Bill[num - 1], Days[num - 1], Price));
                System.out.println("************************************************\n");
                return;
            }
        } else {
            System.out.println("\n>>> Booking Failed: Invalid room number. Please enter a number between 1 and "
                    + TotalRooms + ".");
            return;
        }
    }

    static void ByName() {
        System.out.print("Enter customer name to search: ");
        String name = sc.nextLine();
        int room = 69;

        System.out.println("******************************************");
        System.out.println("SEARCH RESULTS FOR: " + name);
        System.out.println("******************************************");

        for (int i = 0; i < TotalRooms; i++) {
            if (Names[i] != null && name.equalsIgnoreCase(Names[i])) {
                room = i + 1;
                break;
            }
        }

        if (room == 69) {
            System.out.println(">>> No customer found with the name '" + name + "' in the hotel.");
            return;
        }

        if (!booked[room - 1]) {
            System.out.println(">>> Error: Room " + room + " is unexpectedly marked as unbooked. Data inconsistency.");
            return;
        }

        System.out.println("Customer Details:");
        System.out.println(String.format("  %-20s : %s", "Name", Names[room - 1]));
        System.out.println(String.format("  %-20s : %d", "Room Number", room));
        System.out.println(String.format("  %-20s : %d days", "Booked Duration", Days[room - 1]));
        System.out.println("------------------------------------------\n");

        return;
    }

    static void ByRoom() {
        System.out.print("Enter room number (1 to " + TotalRooms + ") to search: ");
        int room = -1;
        try {
            room = sc.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("\n>>> Invalid input. Please enter a number.");
            sc.nextLine();
            return;
        }
        sc.nextLine();

        System.out.println("\n******************************************");
        System.out.println("SEARCH RESULTS FOR ROOM: " + room);
        System.out.println("******************************************");

        if (room > TotalRooms || room < 1) {
            System.out.println(
                    ">>> Invalid room number. This hotel only has " + TotalRooms + " rooms (1 to " + TotalRooms + ").");
            return;
        }

        if (!booked[room - 1]) {
            System.out.println(">>> Room " + room + " is currently **Available** (not booked by anyone).");
            return;
        }

        System.out.println("Occupant Details:");
        System.out.println(String.format("  %-20s : %s", "Customer's Name",
                (Names[room - 1] == null || Names[room - 1].isEmpty() ? "(Name not recorded)" : Names[room - 1])));
        System.out.println(String.format("  %-20s : %d days", "Booked Duration", Days[room - 1]));
        System.out.println("------------------------------------------\n");
        return;
    }

    static void CustomerDetails() {
        int choice;
        do {
            System.out.println("\n*********************************");
            System.out.println("--- CUSTOMER DETAILS SEARCH ---");
            System.out.println("How would you like to check the details?");
            System.out.println("  1. Search By Name");
            System.out.println("  2. Search By Room Number");
            System.out.println("-------------------------------");
            System.out.print("Enter your choice (1 or 2): ");

            choice = -1;
            try {
                choice = sc.nextInt();
            } catch (java.util.InputMismatchException e) {
                System.out.println("\n>>> Invalid input. Please enter a number.");
                sc.nextLine();
                continue;
            }
            sc.nextLine();

            switch (choice) {
                case 1:
                    ByName();
                    break;
                case 2:
                    ByRoom();
                    break;
                default:
                    System.out.println("\n>>> Invalid choice. Please enter '1' or '2'.");
                    continue;
            }
            break;
        } while (true);
    }

    static void Checkout() {
        System.out.println("\n--- ROOM CHECKOUT & BILLING ---");
        while (true) {
            System.out.print("Enter room number to checkout (1 to " + TotalRooms + "): ");
            int room = -1;
            try {
                room = sc.nextInt();
            } catch (java.util.InputMismatchException e) {
                System.out.println("\n>>> Invalid input. Please enter a valid room number.");
                sc.nextLine();
                continue;
            }
            sc.nextLine();

            if (room < 1 || room > TotalRooms) {
                System.out.println("\n>>> Invalid room number. Must be between 1 and " + TotalRooms + ".");
                continue;
            }

            if (!booked[room - 1]) {
                System.out.println("\n>>> Room " + room
                        + " is currently **Available**. Cannot perform checkout on an unbooked room.");
                continue;
            }

            System.out.println("\n****************************************************************");
            System.out.println("                  FINAL BILL FOR ROOM " + room);
            System.out.println("****************************************************************");
            System.out.println(String.format("  %-25s : %s", "Customer Name",
                    (Names[room - 1] == null || Names[room - 1].isEmpty() ? "(Unknown Occupant)" : Names[room - 1])));
            System.out.println(String.format("  %-25s : %d days", "Total Booked Days", Days[room - 1]));
            System.out.println(String.format("  %-25s : INR %,d per day", "Rate per Day", Price));
            System.out.println("----------------------------------------------------------------");
            System.out.println(String.format("  %-25s : ** INR %,d **", "TOTAL AMOUNT DUE", Bill[room - 1]));
            System.out.println("****************************************************************");

            System.out.print("Press ENTER to confirm checkout and clear the room status: ");
            sc.nextLine();

            booked[room - 1] = false;

            System.out.println("\n****************************************************************");
            System.out.println("CHECKOUT COMPLETE! Room " + room + " is now available for booking.");
            System.out.println("Thank you, and have a wonderful day!");
            System.out.println("****************************************************************\n");
            return;
        }
    }
}
