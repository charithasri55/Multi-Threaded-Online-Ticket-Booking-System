package com.ticketbooking.exception;

public class InvalidTicketIdException extends Exception {
    
	private static final long serialVersionUID = 1L;

	public InvalidTicketIdException(String ticketId) {
        super("Invalid ticket ID: '" + ticketId + "'. No such event exists.");
    }
}