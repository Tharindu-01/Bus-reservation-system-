package model;

// import java.util.Arrays;  // ❌ මේක unused නිසා delete කරන්න

public class Bus {
    private int busId;
    private String busName;
    private String route;
    private String departureTime;
    private double price;
    private int totalSeats;
    private boolean[] seats;

    public Bus(int id, String name, String route, String time, double price) {
        this.busId = id;
        this.busName = name;
        this.route = route;
        this.departureTime = time;
        this.price = price;
        this.totalSeats = 40;
        this.seats = new boolean[totalSeats];
        // Demo: පලවෙනි seats 5 book කරපු වගේ හදමු
        for (int i = 0; i < 5 && i < seats.length; i++) {
            seats[i] = true;
        }
    }

    // Getters
    public int getBusId() { return busId; }
    public String getBusName() { return busName; }
    public String getRoute() { return route; }
    public String getDepartureTime() { return departureTime; }
    public double getPrice() { return price; }
    public int getTotalSeats() { return totalSeats; }
    
    // Seat management
    public boolean isSeatBooked(int seatIndex) {
        return seats[seatIndex];
    }
    
    public void bookSeat(int seatIndex) {
        if (seatIndex >= 0 && seatIndex < seats.length) {
            seats[seatIndex] = true;
        }
    }
    
    public void cancelSeat(int seatIndex) {
        if (seatIndex >= 0 && seatIndex < seats.length) {
            seats[seatIndex] = false;
        }
    }
    
    public int getAvailableSeats() {
        int count = 0;
        for (boolean b : seats) if (!b) count++;
        return count;
    }
}