package gui;

import dao.ReportDAO;
import model.Report;

import javax.swing.*;
import java.awt.*;
import java.sql.Date;

public class ReportCrimeForm extends JFrame {

    private ReportDAO reportDAO;

    public ReportCrimeForm() {
        reportDAO = new ReportDAO();
        setTitle("Public System - Report a Crime");
        setSize(350, 300);
        setLocationRelativeTo(null);

        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Your Name:"));
        JTextField txtName = new JTextField();
        panel.add(txtName);

        panel.add(new JLabel("Crime Location:"));
        JTextField txtLocation = new JTextField();
        panel.add(txtLocation);

        panel.add(new JLabel("Description:"));
        JTextArea txtDesc = new JTextArea();
        txtDesc.setLineWrap(true);
        panel.add(new JScrollPane(txtDesc));

        JButton btnSubmit = new JButton("Submit Report");
        JButton btnCancel = new JButton("Cancel");

        panel.add(btnSubmit);
        panel.add(btnCancel);

        btnCancel.addActionListener(e -> dispose());
        btnSubmit.addActionListener(e -> {
            try {
                Report r = new Report(0, txtName.getText(), txtLocation.getText(), 
                        txtDesc.getText(), new Date(System.currentTimeMillis()), "PENDING");
                
                if (reportDAO.addReport(r)) {
                    JOptionPane.showMessageDialog(this, "Thank you. Your report has been submitted to the authorities.");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Error submitting report. Please try again.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "System error.");
            }
        });

        add(panel);
    }
}
