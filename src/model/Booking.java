package model;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

public class Booking {
    private String bookingId;
    private String passengerName;
    private String phone;
    private String destination;
    private String seatNumber;
    private String busName;
    private String route;
    private double price;
    private String timestamp;

    public Booking(String passengerName, String phone, String destination, 
                   String seatNumber, String busName, String route, double price) {
        this.bookingId = "BK" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.passengerName = passengerName;
        this.phone = phone;
        this.destination = destination;
        this.seatNumber = seatNumber;
        this.busName = busName;
        this.route = route;
        this.price = price;
        this.timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }

    public String getBookingId() { return bookingId; }
    public String getPassengerName() { return passengerName; }
    public String getPhone() { return phone; }
    public String getDestination() { return destination; }
    public String getSeatNumber() { return seatNumber; }
    public String getBusName() { return busName; }
    public String getRoute() { return route; }
    public double getPrice() { return price; }
    public String getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return "Booking ID: " + bookingId + "\n" +
               "Passenger: " + passengerName + "\n" +
               "Phone: " + phone + "\n" +
               "Destination: " + destination + "\n" +
               "Seat: " + seatNumber + "\n" +
               "Bus: " + busName + "\n" +
               "Route: " + route + "\n" +
               "Price: LKR " + String.format("%.2f", price) + "\n" +
               "Time: " + timestamp;
    }
}