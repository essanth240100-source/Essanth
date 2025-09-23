import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

class Trip {
    LocalDate date;
    String transport;
    String note;

    Trip(LocalDate date, String transport, String note) {
        this.date = date;
        this.transport = transport;
        this.note = note;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return date.format(formatter) + " by " + transport + " (" + note + ")";
    }
}

public class TravelOraganiser {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Trip> trips = new ArrayList<>();

        // Fixed transport list
        String[] transports = {"Car", "Bike", "Bus", "Train", "Flight"};

        while (true) {
            System.out.println("\n--- Travel Organizer ---");
            System.out.println("1. Add Trip");
            System.out.println("2. Remove Trip");
            System.out.println("3. Show Trips");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Enter date (dd/MM/yyyy): ");
                        String dateStr = sc.nextLine();
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                        LocalDate date = LocalDate.parse(dateStr, formatter);

                        // Transport choice
                        System.out.println("Choose mode of transport:");
                        for (int i = 0; i < transports.length; i++) {
                            System.out.println((i + 1) + ". " + transports[i]);
                        }
                        System.out.print("Enter choice: ");
                        int transportChoice = sc.nextInt();
                        sc.nextLine(); // consume newline

                        String transport = (transportChoice >= 1 && transportChoice <= transports.length) ?
                                            transports[transportChoice - 1] : "Other";

                        // Add note
                        System.out.print("Enter note for this trip: ");
                        String note = sc.nextLine();

                        trips.add(new Trip(date, transport, note));
                        System.out.println("Trip added successfully!");
                    } catch (DateTimeParseException e) {
                        System.out.println("Invalid date format! Please use dd/MM/yyyy.");
                    }
                    break;

                case 2:
                    if (trips.isEmpty()) {
                        System.out.println("No trips to remove.");
                    } else {
                        System.out.println("Enter trip number to remove:");
                        for (int i = 0; i < trips.size(); i++) {
                            System.out.println((i + 1) + ". " + trips.get(i));
                        }
                        int removeIndex = sc.nextInt();
                        if (removeIndex >= 1 && removeIndex <= trips.size()) {
                            trips.remove(removeIndex - 1);
                            System.out.println("Trip removed successfully!");
                        } else {
                            System.out.println("Invalid trip number.");
                        }
                        sc.nextLine(); // consume newline
                    }
                    break;

                case 3:
                    if (trips.isEmpty()) {
                        System.out.println("No trips planned.");
                    } else {
                        System.out.println("Your trips:");
                        for (int i = 0; i < trips.size(); i++) {
                            System.out.println((i + 1) + ". " + trips.get(i));
                        }
                        System.out.println("Total trips: " + trips.size());
                    }
                    break;

                case 4:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
