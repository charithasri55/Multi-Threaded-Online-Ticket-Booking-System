package com.ticketbooking.exception;

public class InsufficientTicketsException extends Exception {
   
	private static final long serialVersionUID = 1L;
	
	private final int requested;
    private final int available;

    public InsufficientTicketsException(int requested, int available) {
        super(String.format("Cannot book %d ticket(s). Only %d ticket(s) available.", requested, available));
        this.requested = requested;
        this.available = available;
    }

    public int getRequested() { return requested; }
    public int getAvailable() { return available; }
}