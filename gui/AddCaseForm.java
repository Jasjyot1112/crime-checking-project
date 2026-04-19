package gui;

import model.Case;
import service.CaseService;

import javax.swing.*;
import java.awt.*;
import java.sql.Date;

public class AddCaseForm extends JFrame {

    private CaseService caseService;

    public AddCaseForm() {
        caseService = new CaseService();
        setTitle("Add New Case");
        setSize(300, 300);
        setLocationRelativeTo(null);

        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Crime Type:"));
        JTextField txtType = new JTextField();
        panel.add(txtType);

        panel.add(new JLabel("Location:"));
        JTextField txtLocation = new JTextField();
        panel.add(txtLocation);

        panel.add(new JLabel("Priority (1-10):"));
        JTextField txtPriority = new JTextField();
        panel.add(txtPriority);

        panel.add(new JLabel("Description:"));
        JTextField txtDesc = new JTextField();
        panel.add(txtDesc);

        JButton btnSave = new JButton("Save Case");
        JButton btnCancel = new JButton("Cancel");

        panel.add(btnSave);
        panel.add(btnCancel);

        btnCancel.addActionListener(e -> dispose());
        btnSave.addActionListener(e -> {
            try {
                Case c = new Case(0, txtType.getText(), txtLocation.getText(), 
                        new Date(System.currentTimeMillis()), "OPEN", 
                        Integer.parseInt(txtPriority.getText()), 0, txtDesc.getText());
                
                if (caseService.addCase(c)) {
                    caseService.triageNewCase(c); // Adds to queues logically
                    JOptionPane.showMessageDialog(this, "Case Added Successfully!");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Error adding case.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid form data! Please ensure Priority is an integer.");
            }
        });

        add(panel);
    }
}
