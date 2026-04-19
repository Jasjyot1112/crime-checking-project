package gui;

import service.CaseService;

import javax.swing.*;
import java.awt.*;

public class AssignCaseForm extends JFrame {

    private CaseService caseService;

    public AssignCaseForm() {
        caseService = new CaseService();
        setTitle("Assign Case");
        setSize(300, 200);
        setLocationRelativeTo(null);

        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Case ID:"));
        JTextField txtCaseId = new JTextField();
        panel.add(txtCaseId);

        panel.add(new JLabel("Officer ID:"));
        JTextField txtOfficerId = new JTextField();
        panel.add(txtOfficerId);

        JButton btnAssign = new JButton("Assign");
        JButton btnCancel = new JButton("Cancel");

        panel.add(btnAssign);
        panel.add(btnCancel);

        btnCancel.addActionListener(e -> dispose());
        btnAssign.addActionListener(e -> {
            try {
                int caseId = Integer.parseInt(txtCaseId.getText());
                int officerId = Integer.parseInt(txtOfficerId.getText());

                if (caseService.assignCase(caseId, officerId)) {
                    JOptionPane.showMessageDialog(this, "Case Assigned to Officer ID: " + officerId);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to assign case. Check IDs.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid IDs.");
            }
        });

        add(panel);
    }
}
