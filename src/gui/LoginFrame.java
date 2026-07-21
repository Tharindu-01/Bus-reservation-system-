package gui;

import model.Admin;
import model.Customer;
import model.User;
import service.Main;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;

class RoundButton extends JButton {
    public RoundButton(String text) {
        super(text);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setForeground(Color.WHITE);
        setFont(new Font("Segoe UI", Font.BOLD, 16));
        setBorder(new EmptyBorder(10, 20, 10, 20));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        if (getModel().isPressed()) {
            g2.setColor(new Color(0, 150, 200));
        } else if (getModel().isRollover()) {
            g2.setColor(new Color(0, 200, 255));
        } else {
            g2.setColor(new Color(0, 150, 210));
        }
        g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 30, 30));
        g2.dispose();
        super.paintComponent(g);
    }
}

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JLabel messageLabel;

    public LoginFrame() {
        initUI();
    }

    private void initUI() {
        setTitle("Bus Reservation System");
        setSize(450, 580);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        GradientPanel mainPanel = new GradientPanel(
                new Color(10, 10, 30),
                new Color(40, 10, 70)
        );
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBorder(new EmptyBorder(30, 30, 30, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = 1;

        JLabel titleIcon = new JLabel("BUS", SwingConstants.CENTER);
        titleIcon.setFont(new Font("Segoe UI", Font.BOLD, 48));
        titleIcon.setForeground(new Color(0, 200, 255));
        gbc.gridy = 0;
        mainPanel.add(titleIcon, gbc);

        JLabel titleLabel = new JLabel("Reservation System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        gbc.gridy = 1;
        mainPanel.add(titleLabel, gbc);

        JLabel subLabel = new JLabel("Sign in to continue your journey", SwingConstants.CENTER);
        subLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subLabel.setForeground(new Color(180, 180, 220));
        gbc.gridy = 2;
        mainPanel.add(subLabel, gbc);

        gbc.gridy = 3;
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)), gbc);

        JLabel userLabel = new JLabel("USERNAME");
        userLabel.setForeground(new Color(180, 180, 220));
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        gbc.gridy = 4;
        mainPanel.add(userLabel, gbc);

        usernameField = new JTextField();
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        usernameField.setBackground(new Color(20, 20, 40));
        usernameField.setForeground(Color.WHITE);
        usernameField.setCaretColor(Color.WHITE);
        usernameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(100, 100, 150), 1),
                new EmptyBorder(10, 15, 10, 15)
        ));
        gbc.gridy = 5;
        mainPanel.add(usernameField, gbc);

        JLabel passLabel = new JLabel("PASSWORD");
        passLabel.setForeground(new Color(180, 180, 220));
        passLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        gbc.gridy = 6;
        mainPanel.add(passLabel, gbc);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        passwordField.setBackground(new Color(20, 20, 40));
        passwordField.setForeground(Color.WHITE);
        passwordField.setCaretColor(Color.WHITE);
        passwordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(100, 100, 150), 1),
                new EmptyBorder(10, 15, 10, 15)
        ));
        gbc.gridy = 7;
        mainPanel.add(passwordField, gbc);

        messageLabel = new JLabel(" ", SwingConstants.CENTER);
        messageLabel.setForeground(new Color(255, 150, 150));
        messageLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        gbc.gridy = 8;
        mainPanel.add(messageLabel, gbc);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        buttonPanel.setOpaque(false);

        RoundButton loginBtn = new RoundButton("LOGIN");
        loginBtn.addActionListener(new LoginAction());

        RoundButton clearBtn = new RoundButton("CLEAR");
        clearBtn.addActionListener(e -> {
            usernameField.setText("");
            passwordField.setText("");
            messageLabel.setText(" ");
        });

        buttonPanel.add(loginBtn);
        buttonPanel.add(clearBtn);

        gbc.gridy = 9;
        gbc.insets = new Insets(30, 10, 10, 10);
        mainPanel.add(buttonPanel, gbc);

        JLabel footer = new JLabel("v2.0 | Java OOP + Data Structures");
        footer.setForeground(new Color(100, 100, 150));
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        gbc.gridy = 10;
        gbc.insets = new Insets(20, 10, 10, 10);
        mainPanel.add(footer, gbc);

        add(mainPanel);
        setVisible(true);
    }

    private class LoginAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            if (username.isEmpty() || password.isEmpty()) {
                messageLabel.setText("Please enter both fields!");
                return;
            }

            User loggedUser = null;

            if (username.equals("admin") && password.equals("admin123")) {
                loggedUser = new Admin(1, "Admin", "admin@bus.com");
            } else if (username.equals("user") && password.equals("pass123")) {
                loggedUser = new Customer(2, "John Doe", "john@mail.com");
            } else if (username.equals("srimal") && password.equals("pass123")) {
                loggedUser = new Customer(3, "Mr. Srimal", "srimal@mail.com");
            }

            if (loggedUser != null) {
                dispose();
                new Main().showDashboard(loggedUser);
            } else {
                messageLabel.setText("Invalid Credentials! (admin, user, srimal)");
            }
        }
    }
}