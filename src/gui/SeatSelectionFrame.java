package gui;

import model.Booking;
import model.Bus;
import model.Passenger;
import datastructures.BookingHistoryStack;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class SeatSelectionFrame extends JFrame {
    private Bus bus;
    private Passenger passenger;
    private BookingHistoryStack historyStack;
    private JButton[][] seatButtons = new JButton[10][4];
    private List<int[]> selectedSeats = new ArrayList<>();
    private JLabel infoLabel;
    private JLabel priceLabel;
    private JLabel availLabel;

    private JTextField nameField;
    private JTextField phoneField;
    private JTextField destinationField;

    public SeatSelectionFrame(Bus bus, Passenger passenger, BookingHistoryStack stack) {
        this.bus = bus;
        this.passenger = passenger;
        this.historyStack = stack;
        initUI();
    }

    private void initUI() {
        setTitle("Seat Selection - " + bus.getBusName());
        setSize(650, 720); // ✅ පොඩි කරලා
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Top Panel
        JPanel topPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        topPanel.setBackground(new Color(20, 30, 60));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel title = new JLabel(bus.getBusName() + " (" + bus.getRoute() + ")", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        topPanel.add(title);

        JLabel timeLabel = new JLabel("Departure: " + bus.getDepartureTime() + " | Price: LKR " + bus.getPrice() + "/=", SwingConstants.CENTER);
        timeLabel.setForeground(new Color(200, 200, 255));
        timeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        topPanel.add(timeLabel);

        availLabel = new JLabel("Available Seats: " + bus.getAvailableSeats() + " / " + bus.getTotalSeats(), SwingConstants.CENTER);
        availLabel.setForeground(new Color(0, 255, 100));
        availLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        topPanel.add(availLabel);

        add(topPanel, BorderLayout.NORTH);

        // Customer Details Panel
        JPanel customerPanel = new JPanel(new GridLayout(3, 2, 8, 8));
        customerPanel.setBackground(new Color(25, 25, 50));
        customerPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(0, 200, 255), 2),
                "Customer Details",
                TitledBorder.CENTER, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 14),
                Color.WHITE
        ));
        customerPanel.setPreferredSize(new Dimension(600, 90));
        customerPanel.setMaximumSize(new Dimension(600, 90));

        JLabel nameLabel = new JLabel("Full Name:");
        nameLabel.setForeground(Color.WHITE);
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        customerPanel.add(nameLabel);

        nameField = new JTextField(passenger.getName());
        nameField.setBackground(new Color(40, 40, 70));
        nameField.setForeground(Color.WHITE);
        nameField.setCaretColor(Color.WHITE);
        nameField.setBorder(BorderFactory.createLineBorder(new Color(100, 100, 150), 1));
        customerPanel.add(nameField);

        JLabel phoneLabel = new JLabel("Phone Number:");
        phoneLabel.setForeground(Color.WHITE);
        phoneLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        customerPanel.add(phoneLabel);

        phoneField = new JTextField();
        phoneField.setBackground(new Color(40, 40, 70));
        phoneField.setForeground(Color.WHITE);
        phoneField.setCaretColor(Color.WHITE);
        phoneField.setBorder(BorderFactory.createLineBorder(new Color(100, 100, 150), 1));
        customerPanel.add(phoneField);

        JLabel destLabel = new JLabel("Destination:");
        destLabel.setForeground(Color.WHITE);
        destLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        customerPanel.add(destLabel);

        destinationField = new JTextField();
        destinationField.setBackground(new Color(40, 40, 70));
        destinationField.setForeground(Color.WHITE);
        destinationField.setCaretColor(Color.WHITE);
        destinationField.setBorder(BorderFactory.createLineBorder(new Color(100, 100, 150), 1));
        customerPanel.add(destinationField);

        add(customerPanel, BorderLayout.NORTH);

        // Seat Grid - 10x4 (A, B, C, D)
        JPanel seatGridPanel = new JPanel(new GridLayout(10, 4, 6, 6));
        seatGridPanel.setBackground(new Color(15, 15, 35));
        seatGridPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        // ✅ Check previously booked seats from Stack
        List<String> bookedSeats = new ArrayList<>();
        for (Booking b : historyStack.getAllBookings()) {
            if (b.getBusName().equals(bus.getBusName())) {
                bookedSeats.add(b.getSeatNumber());
            }
        }

        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 4; col++) {
                int seatIndex = row * 4 + col;
                String seatName = (row + 1) + "" + (char)('A' + col);
                JButton btn = new JButton(seatName);
                btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
                btn.setFocusPainted(false);
                btn.setOpaque(true);
                btn.setBorderPainted(false);
                btn.setBorder(new LineBorder(Color.DARK_GRAY, 1));

                // ✅ Check if seat is already booked (from Stack)
                boolean isBooked = bus.isSeatBooked(seatIndex) || bookedSeats.contains(seatName);

                if (isBooked) {
                    btn.setBackground(new Color(255, 179, 186)); // Red/Rose
                    btn.setForeground(Color.WHITE);
                    btn.setEnabled(false);
                } else {
                    btn.setBackground(new Color(181, 234, 215)); // Pastel Green
                    btn.setForeground(Color.BLACK);
                    btn.addActionListener(new SeatClickListener(row, col, btn));
                }
                seatButtons[row][col] = btn;
                seatGridPanel.add(btn);
            }
        }
        add(seatGridPanel, BorderLayout.CENTER);

        // Bottom Panel
        JPanel bottomPanel = new JPanel(new BorderLayout(8, 8));
        bottomPanel.setBackground(new Color(25, 25, 50));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        infoLabel = new JLabel("Fill details, then click Green Seats to Select", SwingConstants.CENTER);
        infoLabel.setForeground(new Color(200, 200, 255));
        infoLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        bottomPanel.add(infoLabel, BorderLayout.NORTH);

        JPanel actionPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        actionPanel.setOpaque(false);

        priceLabel = new JLabel("Total: LKR 0.00", SwingConstants.CENTER);
        priceLabel.setForeground(Color.YELLOW);
        priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        actionPanel.add(priceLabel);

        JButton bookBtn = new JButton("CONFIRM BOOKING");
        bookBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        bookBtn.setBackground(new Color(0, 200, 80));
        bookBtn.setForeground(Color.WHITE);
        bookBtn.setFocusPainted(false);
        bookBtn.setOpaque(true);
        bookBtn.setBorderPainted(false);
        bookBtn.setBorder(new LineBorder(Color.WHITE, 2));
        bookBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        bookBtn.addActionListener(e -> confirmBooking());
        actionPanel.add(bookBtn);

        bottomPanel.add(actionPanel, BorderLayout.SOUTH);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private class SeatClickListener implements ActionListener {
        int row, col;
        JButton btn;

        public SeatClickListener(int row, int col, JButton btn) {
            this.row = row;
            this.col = col;
            this.btn = btn;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            int seatIndex = row * 4 + col;
            if (bus.isSeatBooked(seatIndex)) return;

            boolean isSelected = false;
            for (int i = 0; i < selectedSeats.size(); i++) {
                int[] s = selectedSeats.get(i);
                if (s[0] == row && s[1] == col) {
                    selectedSeats.remove(i);
                    btn.setBackground(new Color(181, 234, 215));
                    btn.setForeground(Color.BLACK);
                    isSelected = true;
                    break;
                }
            }

            if (!isSelected) {
                selectedSeats.add(new int[]{row, col});
                btn.setBackground(new Color(255, 249, 176));
                btn.setForeground(Color.BLACK);
            }

            int count = selectedSeats.size();
            double total = count * bus.getPrice();
            priceLabel.setText("Total: LKR " + String.format("%.2f", total));

            if (count > 0) {
                infoLabel.setText(count + " seat(s) selected. Confirm booking.");
            } else {
                infoLabel.setText("Fill details, then click Green Seats to Select");
            }
        }
    }

    private void confirmBooking() {
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String destination = destinationField.getText().trim();

        if (name.isEmpty() || phone.isEmpty() || destination.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please fill all customer details (Name, Phone, Destination)!",
                "Missing Info", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (selectedSeats.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select at least one seat!");
            return;
        }

        // ✅ POPUP 1: Booking Save Confirmation
        StringBuilder seatList = new StringBuilder();
        for (int[] pos : selectedSeats) {
            seatList.append((pos[0] + 1)).append((char)('A' + pos[1])).append(", ");
        }
        String seats = seatList.toString();
        if (seats.endsWith(", ")) {
            seats = seats.substring(0, seats.length() - 2);
        }

        String confirmMsg = "Booking Details:\n\n";
        confirmMsg += "Name: " + name + "\n";
        confirmMsg += "Phone: " + phone + "\n";
        confirmMsg += "Destination: " + destination + "\n";
        confirmMsg += "Seats: " + seats + "\n";
        confirmMsg += "Bus: " + bus.getBusName() + "\n";
        confirmMsg += "Total: LKR " + String.format("%.2f", selectedSeats.size() * bus.getPrice());

        int option = JOptionPane.showConfirmDialog(this, confirmMsg, "Confirm Booking", JOptionPane.OK_CANCEL_OPTION);
        if (option != JOptionPane.OK_OPTION) {
            return;
        }

        // ✅ Save Bookings
        List<Booking> bookings = new ArrayList<>();
        for (int[] seatPos : selectedSeats) {
            int row = seatPos[0];
            int col = seatPos[1];
            int seatIndex = row * 4 + col;
            String seatName = (row + 1) + "" + (char) ('A' + col);

            if (bus.isSeatBooked(seatIndex)) continue;

            bus.bookSeat(seatIndex);
            Booking booking = new Booking(name, phone, destination, seatName, bus.getBusName(), bus.getRoute(), bus.getPrice());
            bookings.add(booking);
            historyStack.pushBooking(booking);

            seatButtons[row][col].setBackground(new Color(255, 179, 186));
            seatButtons[row][col].setForeground(Color.WHITE);
            seatButtons[row][col].setEnabled(false);
        }

        selectedSeats.clear();
        priceLabel.setText("Total: LKR 0.00");
        infoLabel.setText("Booking successful! Select more seats or close.");
        availLabel.setText("Available Seats: " + bus.getAvailableSeats() + " / " + bus.getTotalSeats());

        // ✅ POPUP 2: Message Sent Successfully!
        JOptionPane.showMessageDialog(this,
            "✅ Booking saved successfully!\n\n" +
            "Booking ID: " + bookings.get(0).getBookingId() + "\n" +
            "A confirmation message has been sent to your phone.\n" +
            "📱 SMS: Your booking is confirmed!",
            "Message Sent!", JOptionPane.INFORMATION_MESSAGE);

        // Open Receipt
        new ReceiptFrame(name, bus.getBusName(), bus.getRoute(), seats, bookings.size() * bus.getPrice(), null);
    }
}