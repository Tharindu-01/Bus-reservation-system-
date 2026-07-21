package gui;

import datastructures.BookingHistoryStack;
import model.Booking;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class AdminDashboardFrame extends JFrame {
    private BookingHistoryStack historyStack;

    public AdminDashboardFrame(BookingHistoryStack stack) {
        this.historyStack = stack;
        initUI();
    }

    private void initUI() {
        setTitle("Admin Dashboard - All Bookings");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(15, 15, 35));

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(15, 15, 35));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel header = new JLabel("All Bookings", SwingConstants.CENTER); // ✅ "Stack" නැහැ
        header.setFont(new Font("Segoe UI", Font.BOLD, 24));
        header.setForeground(new Color(0, 200, 255));
        mainPanel.add(header, BorderLayout.NORTH);

        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setBackground(new Color(30, 30, 60));
        area.setForeground(Color.WHITE);
        area.setFont(new Font("Monospaced", Font.PLAIN, 14));
        area.setBorder(BorderFactory.createLineBorder(new Color(0, 200, 255), 2));

        List<Booking> bookings = historyStack.getAllBookings();
        StringBuilder sb = new StringBuilder();

        if (bookings.isEmpty()) {
            sb.append("No bookings yet.\n");
        } else {
            sb.append("Total Bookings: ").append(bookings.size()).append("\n");
            sb.append("=".repeat(50)).append("\n\n");
            for (int i = bookings.size() - 1; i >= 0; i--) {
                Booking b = bookings.get(i);
                sb.append("Booking #").append(bookings.size() - i).append("\n");
                sb.append("ID: ").append(b.getBookingId()).append("\n");
                sb.append("Passenger: ").append(b.getPassengerName()).append("\n");
                sb.append("Phone: ").append(b.getPhone()).append("\n");
                sb.append("Destination: ").append(b.getDestination()).append("\n");
                sb.append("Seat: ").append(b.getSeatNumber()).append("\n");
                sb.append("Bus: ").append(b.getBusName()).append("\n");
                sb.append("Route: ").append(b.getRoute()).append("\n");
                sb.append("Price: LKR ").append(String.format("%.2f", b.getPrice())).append("\n");
                sb.append("Time: ").append(b.getTimestamp()).append("\n");
                sb.append("-".repeat(40)).append("\n\n");
            }
        }

        area.setText(sb.toString());
        mainPanel.add(new JScrollPane(area), BorderLayout.CENTER);

        JButton closeBtn = new JButton("CLOSE");
        closeBtn.setBackground(Color.DARK_GRAY);
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        closeBtn.setFocusPainted(false);
        closeBtn.setOpaque(true);
        closeBtn.setBorderPainted(false);
        closeBtn.addActionListener(e -> dispose());
        mainPanel.add(closeBtn, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }
}