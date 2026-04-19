package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainApp extends JFrame {

    public MainApp() {
        setTitle("Crime Management System - Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center window
        
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lblTitle = new JLabel("Crime Management Login", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        
        JButton btnAdminLogin = new JButton("Admin / Police Officer Login");
        JButton btnPublicReport = new JButton("Public - Report a Crime");
        
        btnAdminLogin.addActionListener(e -> {
            new Dashboard().setVisible(true);
            this.dispose();
        });

        btnPublicReport.addActionListener(e -> {
            new ReportCrimeForm().setVisible(true);
        });

        panel.add(lblTitle);
        panel.add(new JLabel("")); // Spacer
        panel.add(btnAdminLogin);
        panel.add(btnPublicReport);

        add(panel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainApp().setVisible(true);
        });
    }
}
