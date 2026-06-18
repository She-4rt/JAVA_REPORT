import java.util.Scanner;

class Flight {
    int totalSeats;
    String[] seats;

    // Constructor
    Flight(int n) {
        totalSeats = n;
        seats = new String[n];
    }

    // Book Seat
    void bookSeat(String name) {
        for (int i = 0; i < totalSeats; i++) {
            if (seats[i] == null) {
                seats[i] = name;
                System.out.println(name + " booked successfully.");
                return;
            }
        }
        System.out.println("Flight Full!");
    }

    // Display Seats
    void displaySeats() {
        System.out.println("\nSeat Status:");
        for (int i = 0; i < totalSeats; i++) {
            if (seats[i] == null) {
                System.out.println("Seat " + (i + 1) + ": Empty");
            } else {
                System.out.println("Seat " + (i + 1) + ": " + seats[i]);
            }
        }
    }
}

public class SEMJAVAPROJECT {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of seats: ");
        int n = sc.nextInt();

        Flight f = new Flight(n);

        int choice;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Book Seat");
            System.out.println("2. View Seats");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            if (choice == 1) {
                sc.nextLine(); // Clear buffer

                System.out.print("Enter Passenger Name: ");
                String name = sc.nextLine();

                f.bookSeat(name);

            } else if (choice == 2) {

                f.displaySeats();

            } else if (choice != 3) {

                System.out.println("Invalid Choice!");

            }

        } while (choice != 3);

        System.out.println("Thank You!");
        sc.close();
    }
}