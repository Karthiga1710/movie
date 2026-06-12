package web_page;

import web_page.BookingService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookingService service = new BookingService();

        while (true) {

            System.out.println("\n===== MOVIE TICKET BOOKING SYSTEM =====");
            System.out.println("1. View Movies");
            System.out.println("2. Book Ticket");
            System.out.println("3. View Bookings");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    service.showMovies();
                    break;

                case 2:
                    service.showMovies();
                    System.out.print("Enter Movie ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter Seats: ");
                    int seats = sc.nextInt();
                    service.bookTicket(id, seats);
                    break;

                case 3:
                    service.viewBookings();
                    break;

                case 4:
                    System.out.print("Enter Booking ID: ");
                    int bid = sc.nextInt();
                    service.cancelBooking(bid);
                    break;

                case 5:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}



