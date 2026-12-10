package com.tka;

abstract class Transport {

	int bookingId;
	String passengerName;
	String source;
	String destination;

	Transport(int bookingId, String passengerName, String source, String destination) {

		this.bookingId = bookingId;
		this.passengerName = passengerName;
		this.source = source;
		this.destination = destination;
	}

	abstract void displayDetails();
}
