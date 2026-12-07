
import java.util.LinkedList;
import java.util.Scanner;

public class BusRouteManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LinkedList<String> busStops = new LinkedList<>();

        int choice;

        do {
            System.out.println("\n===== BUS ROUTE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Bus Stop at Beginning");
            System.out.println("2. Add Bus Stop at End");
            System.out.println("3. Add Bus Stop at Specific Position");
            System.out.println("4. Remove Bus Stop by Name");
            System.out.println("5. Remove Bus Stop by Position");
            System.out.println("6. Search Bus Stop");
            System.out.println("7. Display Bus Route");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter bus stop name: ");
                    String first = sc.nextLine();

                    busStops.addFirst(first);

                    System.out.println("Bus stop added at beginning successfully!");
                    break;

                case 2:
                    System.out.print("Enter bus stop name: ");
                    String last = sc.nextLine();

                    busStops.addLast(last);

                    System.out.println("Bus stop added at end successfully!");
                    break;

                case 3:
                    System.out.print("Enter bus stop name: ");
                    String stop = sc.nextLine();

                    System.out.print("Enter position (1 to "
                            + (busStops.size() + 1) + "): ");
                    int pos = sc.nextInt();
                    sc.nextLine();

                    if (pos >= 1 && pos <= busStops.size() + 1) {
                        busStops.add(pos - 1, stop);
                        System.out.println("Bus stop added successfully!");
                    } else {
                        System.out.println("Invalid position!");
                    }
                    break;

                case 4:
                    System.out.print("Enter bus stop name to remove: ");
                    String removeName = sc.nextLine();

                    if (busStops.remove(removeName)) {
                        System.out.println("Bus stop removed successfully!");
                    } else {
                        System.out.println("Bus stop not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter position to remove: ");
                    int removePos = sc.nextInt();
                    sc.nextLine();

                    if (removePos >= 1 &&
                            removePos <= busStops.size()) {

                        String removed = busStops.remove(removePos - 1);

                        System.out.println(removed +
                                " removed successfully!");
                    } else {
                        System.out.println("Invalid position!");
                    }
                    break;

                case 6:
                    System.out.print("Enter bus stop to search: ");
                    String search = sc.nextLine();

                    if (busStops.contains(search)) {
                        System.out.println("Bus stop found: " + search);
                    } else {
                        System.out.println("Bus stop not found!");
                    }
                    break;

                case 7:
                    System.out.println("\n----- BUS ROUTE -----");

                    if (busStops.isEmpty()) {
                        System.out.println("No bus stops available!");
                    } else {
                        for (int i = 0; i < busStops.size(); i++) {
                            System.out.println((i + 1) + ". "
                                    + busStops.get(i));
                        }
                    }
                    break;

                case 8:
                    System.out.println("Exiting Bus Route Management System...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 8);
        System.out.println("NAME-KRUPA H REDDY,USN-1WN25CS114");
        sc.close();
    }
}
