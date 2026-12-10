package com.tka;


import java.util.ArrayList;

class FlightBooking extends Transport
        implements Booking, ReservationManagement, Payment {

    static ArrayList<FlightBooking> reservations =
            new ArrayList<>();

    FlightBooking(int id, String name,
                  String source, String destination) {

        super(id, name, source, destination);
    }

    public void bookTicket() {
        reservations.add(this);
        System.out.println("Flight ticket booked successfully!");
    }

    public void makePayment(double amount) {
        System.out.println("Payment successful: Rs." + amount);
    }

    public void viewReservation() {
        for (FlightBooking f : reservations) {
            f.displayDetails();
        }
    }

    public void cancelReservation() {
        if (reservations.remove(this)) {
            System.out.println("Flight reservation cancelled!");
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
