package com.ticketbooking.exception;

public class BookingNotFoundException extends Exception {
    
	private static final long serialVersionUID = 1L;

	public BookingNotFoundException(String bookingId) {
        super("Booking not found with ID: '" + bookingId + "'.");
    }
}