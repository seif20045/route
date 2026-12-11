
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        char[][] seats = new char[5][6];

        String[] movieNames = {
                "Superman",
                "Avatar",
                "Minecraft",
                "Inside Out",
                "F1"
        };
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 6; j++) {
                seats[i][j] = 'O';
            }
        }

        int choice;

        do {

            System.out.println("\n===== CINEMA TICKET BOOKING =====");
            System.out.println("1. Display Seats");
            System.out.println("2. Book Seat");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Show All Movies");
            System.out.println("5. Show Available and Booked Seats");
            System.out.println("0. Exit");
            System.out.println("=================================");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    displaySeats(seats);
                    break;

                case 2:
                    bookSeat(seats, input);
                    break;

                case 3:
                    cancelBooking(seats, input);
                    break;

                case 4:
                    showMovies(movieNames);
                    break;

                case 5:
                    showSeatCount(seats);
                    break;

                case 0:
                    System.out.println("Thank you for visiting our cinema!");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (choice != 0);

        input.close();
    }

    public static void displaySeats(char[][] seats) {

        System.out.println("\nCinema Seats:");

        for (int i = 0; i < seats.length; i++) {

            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] + " ");
            }

            System.out.println();
        }
    }

    // Book Seat
    public static void bookSeat(char[][] seats, Scanner input) {

        System.out.print("Enter seat number (Example: 12): ");
        int seatNumber = input.nextInt();

        int row = seatNumber / 10;
        int column = seatNumber % 10;

        if (row < 1 || row > 5 || column < 1 || column > 6) {
            System.out.println("Invalid Seat.");
        }
        else if (seats[row - 1][column - 1] == 'X') {
            System.out.println("Seat already booked.");
        }
        else {
            seats[row - 1][column - 1] = 'X';
            System.out.println("Seat booked successfully!");
        }
    }

    public static void cancelBooking(char[][] seats, Scanner input) {

        System.out.print("Enter seat number to cancel (Example: 12): ");
        int seatNumber = input.nextInt();

        int row = seatNumber / 10;
        int column = seatNumber % 10;

        if (row < 1 || row > 5 || column < 1 || column > 6) {
            System.out.println("Invalid Seat.");
        }
        else if (seats[row - 1][column - 1] == 'O') {
            System.out.println("This seat is not booked.");
        }
        else {
            seats[row - 1][column - 1] = 'O';
            System.out.println("Booking cancelled successfully!");
        }
    }

    public static void showMovies(String[] movieNames) {

        System.out.println("\nAvailable Movies:");

        for (int i = 0; i < movieNames.length; i++) {
            System.out.println((i + 1) + ". " + movieNames[i]);
        }
    }
    public static void showSeatCount(char[][] seats) {

        int available = 0;
        int booked = 0;

        for (int i = 0; i < seats.length; i++) {

            for (int j = 0; j < seats[i].length; j++) {

                if (seats[i][j] == 'O') {
                    available++;
                }
                else {
                    booked++;
                }
            }
        }

        System.out.println("Available Seats: " + available);
        System.out.println("Booked Seats: " + booked);
    }
}
