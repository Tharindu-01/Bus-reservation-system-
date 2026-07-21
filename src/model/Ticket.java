package model;

public class Ticket {
    private static int counter = 100;
    private int ticketId;
    public Ticket() { this.ticketId = ++counter; }
    public int getTicketId() { return ticketId; }
}