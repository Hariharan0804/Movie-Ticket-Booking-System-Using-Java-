import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class MovieTicketBooking {

    static final int TOTAL_SEATS = 30;
    static boolean[] seats = new boolean[TOTAL_SEATS];
    static final int PRICE_PER_SEAT = 150;

    static String[] movies = {
            "Avengers Endgame",
            "Interstellar",
            "Leo",
            "Jailer"
    };

    static int totalEarnings = 0;

    static class Booking {
        String id;
        String name;
        String movie;
        int seatsBooked;
        int amount;

        Booking(String id, String name, String movie, int seatsBooked, int amount) {
            this.id = id;
            this.name = name;
            this.movie = movie;
            this.seatsBooked = seatsBooked;
            this.amount = amount;
        }
    }

    static ArrayList<Booking> history = new ArrayList<>();

    public static void displayMovies() {
        System.out.println("\n🎬 Movies:");
        for (int i = 0; i < movies.length; i++) {
            System.out.println((i + 1) + ". " + movies[i]);
        }
    }

    public static void displaySeats() {
        System.out.println("\n💺 Seats:");
        for (int i = 0; i < TOTAL_SEATS; i++) {
            System.out.print(seats[i] ? "[X] " : "[" + (i + 1) + "] ");
            if ((i + 1) % 10 == 0) System.out.println();
        }
    }

    // FIXED MOVIE SELECTION (RETRY LOOP)
    public static int selectMovie(Scanner sc) {
        int choice;

        while (true) {
            displayMovies();
            System.out.print("Select movie (1-" + movies.length + "): ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= movies.length) {
                return choice - 1;
            }

            System.out.println("❌ Invalid movie! Try again.");
        }
    }

    public static String generateTicketId() {
        return "T" + new Random().nextInt(100000);
    }

    public static void bookTickets(String name, String movie, int[] seatNos) {

        int booked = 0;

        String ticketId = generateTicketId();

        System.out.println("\n================ RECEIPT ================");
        System.out.println("🎟 Ticket ID   : " + ticketId);
        System.out.println("👤 Name        : " + name);
        System.out.println("🎬 Movie       : " + movie);

        System.out.print("💺 Seats       : ");

        for (int s : seatNos) {

            if (s < 1 || s > TOTAL_SEATS) continue;

            if (!seats[s - 1]) {
                seats[s - 1] = true;
                System.out.print(s + " ");
                booked++;
            }
        }

        int amount = booked * PRICE_PER_SEAT;
        totalEarnings += amount;

        System.out.println("\n💰 Amount      : ₹" + amount);
        System.out.println("========================================");

        history.add(new Booking(ticketId, name, movie, booked, amount));
    }

    public static void showHistory() {
        System.out.println("\n📜 Booking History:");

        if (history.isEmpty()) {
            System.out.println("No bookings yet!");
            return;
        }

        for (Booking b : history) {
            System.out.println(b.id + " | " + b.name + " | " + b.movie +
                    " | Seats: " + b.seatsBooked + " | ₹" + b.amount);
        }

        System.out.println("💰 Total Earnings: ₹" + totalEarnings);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== MOVIE SYSTEM =====");
            System.out.println("1. View Seats");
            System.out.println("2. Book Tickets");
            System.out.println("3. View History");
            System.out.println("4. Exit");
            System.out.print("Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displaySeats();
                    break;

                case 2:

                    sc.nextLine();

                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    int movieIndex = selectMovie(sc);

                    displaySeats();

                    System.out.print("How many seats?: ");
                    int n = sc.nextInt();

                    int[] seatsToBook = new int[n];

                    for (int i = 0; i < n; i++) {
                        System.out.print("Seat " + (i + 1) + ": ");
                        seatsToBook[i] = sc.nextInt();
                    }

                    bookTickets(name, movies[movieIndex], seatsToBook);
                    break;

                case 3:
                    showHistory();
                    break;

                case 4:
                    System.out.println("Bye 🎬");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
