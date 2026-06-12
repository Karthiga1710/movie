package web_page;

import web_page.Movie;
import web_page.Booking;

import java.util.ArrayList;

public class BookingService {

    ArrayList<Movie> movies = new ArrayList<>();
    ArrayList<Booking> bookings = new ArrayList<>();
    int bookingId = 1;

    public BookingService() {
        movies.add(new Movie(1, "Leo", 10));
        movies.add(new Movie(2, "Jailer", 8));
        movies.add(new Movie(3, "Avengers", 5));
    }

    public void showMovies() {
        System.out.println("\n--- Available Movies ---");
        for (Movie m : movies) {
            System.out.println(m.id + ". " + m.name + " | Seats: " + m.availableSeats);
        }
    }

    public void bookTicket(int movieId, int seats) {

        for (Movie m : movies) {
            if (m.id == movieId) {

                if (m.availableSeats >= seats) {
                    m.availableSeats -= seats;

                    Booking b = new Booking(bookingId++, m.name, seats);
                    bookings.add(b);

                    System.out.println("Ticket Booked Successfully! Booking ID: " + b.bookingId);
                } else {
                    System.out.println("Not enough seats available!");
                }
                return;
            }
        }

        System.out.println("Movie not found!");
    }

    public void viewBookings() {
        System.out.println("\n--- Bookings ---");

        if (bookings.isEmpty()) {
            System.out.println("No bookings yet!");
            return;
        }

        for (Booking b : bookings) {
            System.out.println("ID: " + b.bookingId + " | Movie: " + b.movieName + " | Seats: " + b.seats);
        }
    }

    public void cancelBooking(int id) {

        for (Booking b : bookings) {
            if (b.bookingId == id) {

                for (Movie m : movies) {
                    if (m.name.equals(b.movieName)) {
                        m.availableSeats += b.seats;
                        break;
                    }
                }

                bookings.remove(b);
                System.out.println("Booking Cancelled!");
                return;
            }
        }

        System.out.println("Booking not found!");
    }
}
