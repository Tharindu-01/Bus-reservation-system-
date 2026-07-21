package gui;

import model.Ticket;

import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class ReceiptFrame extends JFrame {
    private String passengerName;
    private String busName;
    private String route;
    private String seats;
    private double totalPrice;
    private List<Ticket> tickets;

    public ReceiptFrame(String passengerName, String busName, String route, String seats, double totalPrice, List<Ticket> tickets) {
        this.passengerName = passengerName;
        this.busName = busName;
        this.route = route;
        this.seats = seats;
        this.totalPrice = totalPrice;
        this.tickets = tickets;
        initUI();
    }

    private void initUI() {
        setTitle("🧾 Booking Receipt");
        setSize(450, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(30, 30, 60));

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(new Color(40, 40, 70));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("BOOKING RECEIPT", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(new Color(0, 200, 255));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(title);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        JPanel sep = new JPanel();
        sep.setBackground(new Color(0, 200, 255));
        sep.setMaximumSize(new Dimension(350, 2));
        sep.setPreferredSize(new Dimension(350, 2));
        mainPanel.add(sep);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        JTextArea details = new JTextArea();
        details.setEditable(false);
        details.setBackground(new Color(50, 50, 80));
        details.setForeground(Color.WHITE);
        details.setFont(new Font("Monospaced", Font.PLAIN, 14));
        details.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String date = sdf.format(new Date());

        // ✅ text variable එක FINAL කරන්න
        final String text = 
            "  Date & Time : " + date + "\n" +
            "  -----------------------------------\n" +
            "  Passenger   : " + passengerName + "\n" +
            "  Bus         : " + busName + "\n" +
            "  Route       : " + route + "\n" +
            "  Seats       : " + seats + "\n" +
            "  -----------------------------------\n" +
            "  Total Price : LKR " + String.format("%.2f", totalPrice) + "\n" +
            "  Tickets     : " + tickets.size() + "\n" +
            "  -----------------------------------\n" +
            "  Thank you for booking with us!\n" +
            "  Have a safe journey!";

        details.setText(text);
        details.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(details);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 25)));

        // Buttons
        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        btnPanel.setOpaque(false);
        btnPanel.setMaximumSize(new Dimension(380, 50));

        JButton downloadBtn = new JButton("⬇ DOWNLOAD .TXT");
        downloadBtn.setBackground(new Color(0, 200, 100));
        downloadBtn.setForeground(Color.WHITE);
        downloadBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        downloadBtn.setFocusPainted(false);
        downloadBtn.setOpaque(true);
        downloadBtn.setBorderPainted(false);
        downloadBtn.addActionListener(e -> downloadReceipt(text)); // ✅ final variable use කරනවා

        JButton closeBtn = new JButton("✖ CLOSE");
        closeBtn.setBackground(new Color(180, 60, 60));
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        closeBtn.setFocusPainted(false);
        closeBtn.setOpaque(true);
        closeBtn.setBorderPainted(false);
        closeBtn.addActionListener(e -> dispose());

        btnPanel.add(downloadBtn);
        btnPanel.add(closeBtn);
        mainPanel.add(btnPanel);

        add(mainPanel);
        setVisible(true);
    }

    private void downloadReceipt(String content) {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new java.io.File("Booking_Receipt.txt"));
        int option = chooser.showSaveDialog(this);
        if (option == JFileChooser.APPROVE_OPTION) {
            try (PrintWriter out = new PrintWriter(new FileWriter(chooser.getSelectedFile()))) {
                out.print(content);
                JOptionPane.showMessageDialog(this, "✅ Receipt downloaded successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "❌ Error saving file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}