package service;

import datastructures.*;
import model.*;
import gui.GradientPanel;
import gui.LoginFrame;
import gui.SeatSelectionFrame;
import gui.AdminDashboardFrame;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class Main {

    private static BusSearchTree busTree = new BusSearchTree();
    private static RouteList routeList = new RouteList();
    private static WaitingQueue waitingQueue = new WaitingQueue();
    private static BookingHistoryStack historyStack = new BookingHistoryStack();

    static {
        busTree.insert(new Bus(101, "Kandy Super Lux", "Colombo → Kandy", "08:00 AM", 850.00));
        busTree.insert(new Bus(205, "Galle Super Lux", "Colombo → Galle", "10:30 PM", 1200.00));
        busTree.insert(new Bus(310, "Negombo Super Lux", "Colombo → Negombo", "02:15 PM", 550.00));
        busTree.insert(new Bus(415, "Jaffna Super Lux", "Colombo → Jaffna", "06:00 AM", 2500.00));

        routeList.addBus(new Bus(1, "Colombo - Kandy", "", "", 0));
        routeList.addBus(new Bus(2, "Colombo - Galle", "", "", 0));

        waitingQueue.addPassenger(new Passenger("Saman"));
        waitingQueue.addPassenger(new Passenger("Kamal"));
        
        // Demo Bookings
        historyStack.pushBooking(new Booking("Demo User", "0771234567", "Kandy", "1A", "Kandy Super Lux", "Colombo → Kandy", 850.00));
        historyStack.pushBooking(new Booking("Demo User2", "0777654321", "Galle", "2B", "Galle Super Lux", "Colombo → Galle", 1200.00));
        historyStack.pushBooking(new Booking("Tharindu", "0702056840", "Colombo-Kandy", "3C", "Kandy Super Lux", "Colombo → Kandy", 850.00));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) { e.printStackTrace(); }
            new LoginFrame();
        });
    }

    public void showDashboard(User user) {
        JFrame dash = new JFrame("Dashboard - " + user.getName());
        dash.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        dash.setSize(700, 750);
        dash.setLocationRelativeTo(null);
        dash.setResizable(false);

        GradientPanel panel = new GradientPanel(new Color(8, 8, 28), new Color(30, 10, 50));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(60, 40, 40, 40));

        panel.add(Box.createRigidArea(new Dimension(0, 20)));

        JLabel welcome = new JLabel("Welcome, " + user.getName() + "!");
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 32));
        welcome.setForeground(new Color(0, 200, 255));
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(welcome);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));

        JLabel roleLabel = new JLabel("Role: " + user.getRole());
        roleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        roleLabel.setForeground(new Color(180, 180, 220));
        roleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(roleLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 40)));

        JPanel cardPanel = new JPanel(new GridLayout(2, 2, 30, 30));
        cardPanel.setOpaque(false);
        cardPanel.setMaximumSize(new Dimension(600, 300));
        cardPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        cardPanel.add(createStatCard(String.valueOf(busTree.size()), "Available Buses", new Color(0, 150, 255)));
        cardPanel.add(createStatCard(String.valueOf(routeList.size()), "Active Routes", new Color(255, 160, 0)));
        cardPanel.add(createStatCard(String.valueOf(waitingQueue.size()), "Passengers Waiting", new Color(180, 0, 255)));
        cardPanel.add(createStatCard(String.valueOf(historyStack.size()), "Total Bookings", new Color(0, 220, 120))); // ✅ "Stack" නැහැ

        panel.add(cardPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 40)));

        JButton browseBtn = new JButton(" BROWSE BUSES & BOOK ");
        browseBtn.setFont(new Font("Segoe UI", Font.BOLD, 22));
        browseBtn.setBackground(new Color(0, 180, 255));
        browseBtn.setForeground(Color.WHITE);
        browseBtn.setFocusPainted(false);
        browseBtn.setOpaque(true);
        browseBtn.setBorderPainted(false);
        browseBtn.setMaximumSize(new Dimension(500, 70));
        browseBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        browseBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        browseBtn.addActionListener(e -> openBusExplorer(user));
        browseBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) { browseBtn.setBackground(new Color(0, 200, 255)); }
            public void mouseExited(java.awt.event.MouseEvent evt) { browseBtn.setBackground(new Color(0, 180, 255)); }
        });
        panel.add(browseBtn);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));

        if (user.getRole().equals("ADMIN")) {
            JButton adminBtn = new JButton(" ADMIN DASHBOARD (All Bookings) "); // ✅ "Stack" නැහැ
            adminBtn.setFont(new Font("Segoe UI", Font.BOLD, 18));
            adminBtn.setBackground(new Color(200, 100, 0));
            adminBtn.setForeground(Color.WHITE);
            adminBtn.setFocusPainted(false);
            adminBtn.setOpaque(true);
            adminBtn.setBorderPainted(false);
            adminBtn.setMaximumSize(new Dimension(500, 60));
            adminBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
            adminBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            adminBtn.addActionListener(e -> {
                new AdminDashboardFrame(historyStack);
            });
            panel.add(adminBtn);
            panel.add(Box.createRigidArea(new Dimension(0, 15)));
        }

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        logoutBtn.setBackground(new Color(40, 40, 70));
        logoutBtn.setForeground(new Color(200, 200, 220));
        logoutBtn.setFocusPainted(false);
        logoutBtn.setOpaque(true);
        logoutBtn.setBorderPainted(false);
        logoutBtn.setMaximumSize(new Dimension(220, 50));
        logoutBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoutBtn.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(100, 100, 150), 2, true),
                new EmptyBorder(10, 25, 10, 25)
        ));
        logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutBtn.addActionListener(e -> {
            dash.dispose();
            new LoginFrame();
        });
        logoutBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                logoutBtn.setBackground(new Color(80, 30, 30));
                logoutBtn.setForeground(Color.WHITE);
                logoutBtn.setBorder(new LineBorder(Color.RED, 2, true));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                logoutBtn.setBackground(new Color(40, 40, 70));
                logoutBtn.setForeground(new Color(200, 200, 220));
                logoutBtn.setBorder(new LineBorder(new Color(100, 100, 150), 2, true));
            }
        });
        panel.add(logoutBtn);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));

        dash.add(panel);
        dash.setVisible(true);
    }

    private JPanel createStatCard(String number, String label, Color accentColor) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(new Color(20, 20, 45));
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(accentColor, 3, true),
                new EmptyBorder(20, 20, 20, 20)
        ));
        card.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel numLabel = new JLabel(number);
        numLabel.setFont(new Font("Segoe UI", Font.BOLD, 48));
        numLabel.setForeground(accentColor);
        numLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel textLabel = new JLabel(label);
        textLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        textLabel.setForeground(new Color(220, 220, 255));
        textLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(numLabel);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(textLabel);
        card.add(Box.createRigidArea(new Dimension(0, 5)));

        return card;
    }

    private void openBusExplorer(User user) {
        JFrame explorer = new JFrame("Select Your Bus");
        explorer.setSize(700, 480);
        explorer.setLocationRelativeTo(null);
        explorer.setLayout(new BoxLayout(explorer.getContentPane(), BoxLayout.Y_AXIS));
        explorer.getContentPane().setBackground(new Color(15, 15, 35));

        Bus[] buses = {
            new Bus(101, "Kandy Super Lux", "Colombo → Kandy", "08:00 AM", 850.00),
            new Bus(205, "Galle Super Lux", "Colombo → Galle", "10:30 PM", 1200.00),
            new Bus(310, "Negombo Super Lux", "Colombo → Negombo", "02:15 PM", 550.00),
            new Bus(415, "Jaffna Super Lux", "Colombo → Jaffna", "06:00 AM", 2500.00)
        };

        for (Bus b : buses) {
            JPanel card = new JPanel(new BorderLayout(10, 10));
            card.setBackground(new Color(30, 30, 60));
            card.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(new Color(0, 200, 255), 1),
                    new EmptyBorder(15, 20, 15, 20)
            ));
            card.setMaximumSize(new Dimension(650, 90));
            card.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel info = new JLabel("<html><b style='color:#FFFFFF;font-size:15px;'>" + b.getBusName() + "</b> " +
                    "<span style='color:#AAAAAA;'>|</span> <span style='color:#FFD700;'>" + b.getRoute() + "</span>" +
                    " <span style='color:#AAAAAA;'>|</span> <span style='color:#FFA500;'>" + b.getDepartureTime() + "</span>" +
                    " <span style='color:#AAAAAA;'>|</span> <b style='color:#00FF00;'>LKR " + String.format("%.2f", b.getPrice()) + "</b>" +
                    " <span style='color:#AAAAAA;'>|</span> Seats: <b style='color:#00FF00;'>" + b.getAvailableSeats() + " left</b></html>");
            info.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            card.add(info, BorderLayout.CENTER);

            JButton selectBtn = new JButton("SELECT");
            selectBtn.setBackground(new Color(0, 200, 100));
            selectBtn.setForeground(Color.WHITE);
            selectBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
            selectBtn.setFocusPainted(false);
            selectBtn.setOpaque(true);
            selectBtn.setBorderPainted(false);
            selectBtn.setBorder(new LineBorder(Color.WHITE, 1));
            selectBtn.addActionListener(e -> {
                explorer.dispose();
                new SeatSelectionFrame(b, new Passenger(user.getName()), historyStack);
            });
            card.add(selectBtn, BorderLayout.EAST);

            explorer.getContentPane().add(card);
            explorer.getContentPane().add(Box.createRigidArea(new Dimension(0, 8)));
        }

        JButton closeBtn = new JButton("CLOSE");
        closeBtn.setBackground(Color.DARK_GRAY);
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        closeBtn.setFocusPainted(false);
        closeBtn.setOpaque(true);
        closeBtn.setBorderPainted(false);
        closeBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        closeBtn.addActionListener(e -> explorer.dispose());
        explorer.getContentPane().add(Box.createRigidArea(new Dimension(0, 20)));
        explorer.getContentPane().add(closeBtn);
        explorer.getContentPane().add(Box.createRigidArea(new Dimension(0, 20)));

        explorer.setVisible(true);
    }
}