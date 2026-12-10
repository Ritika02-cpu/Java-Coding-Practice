package com.tka;


import java.util.ArrayList;

class TrainBooking extends Transport
        implements Booking, ReservationManagement, Payment {

    static ArrayList<TrainBooking> reservations =
            new ArrayList<>();

    TrainBooking(int id, String name,
                 String source, String destination) {

        super(id, name, source, destination);
    }

    public void bookTicket() {
        reservations.add(this);
        System.out.println("Train ticket booked successfully!");
    }

    public void makePayment(double amount) {
        System.out.println("Payment successful: Rs." + amount);
    }

    public void viewReservation() {
        for (TrainBooking t : reservations) {
            t.displayDetails();
        }
    }

    public void cancelReservation() {
        if (reservations.remove(this)) {
            System.out.println("Train reservation cancelled!");
        } else {
            System.out.println("Reservation not found!");
        }
    }

    void displayDetails() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Passenger Name: " + passengerName);
        System.out.println("Source: " + source);
        System.out.println("Destination: " + destination);
    }
}
