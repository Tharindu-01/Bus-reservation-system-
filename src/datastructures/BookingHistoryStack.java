package datastructures;

import model.Booking;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class BookingHistoryStack {
    private Stack<Booking> history = new Stack<>();

    public void pushBooking(Booking booking) {
        history.push(booking);
        System.out.println("Booking added: " + booking.getBookingId());
    }

    public Booking undoLastBooking() {
        if (!history.isEmpty()) {
            return history.pop();
        }
        return null;
    }

    public int size() {
        return history.size();
    }

    public boolean isEmpty() {
        return history.isEmpty();
    }

    public List<Booking> getAllBookings() {
        return new ArrayList<>(history);
    }

    public void viewHistory() {
        System.out.println("Booking History (Stack): " + history.size() + " entries.");
    }
}