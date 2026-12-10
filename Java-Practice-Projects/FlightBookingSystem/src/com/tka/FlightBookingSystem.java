package com.tka;


public class FlightBookingSystem {

    public static void main(String[] args) {

        // Flight Booking
        FlightBooking f1 = new FlightBooking(
            101, "Rahul", "Pune", "Mumbai"
        );

        System.out.println("===== FLIGHT BOOKING =====");

        f1.bookTicket();
        f1.makePayment(5000);

        System.out.println("\nFlight Reservation Details:");
        f1.viewReservation();

        // Train Booking
        TrainBooking t1 = new TrainBooking(
            102, "Amit", "Pune", "Delhi"
        );

        System.out.println("\n===== TRAIN BOOKING =====");

        t1.bookTicket();
        t1.makePayment(1500);

        System.out.println("\nTrain Reservation Details:");
        t1.viewReservation();

        // Cancel Booking
        System.out.println("\n===== CANCEL BOOKING =====");

        f1.cancelReservation();
    }
}
