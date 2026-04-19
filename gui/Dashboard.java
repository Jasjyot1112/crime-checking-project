package gui;

import service.CaseService;
import model.Case;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class Dashboard extends JFrame {

    private CaseService caseService;
    private JTable caseTable;
    private DefaultTableModel tableModel;

    public Dashboard() {
        caseService = new CaseService();
        setTitle("Police Dashboard - Crime Management");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initUI();
        loadCases();
        
        // Start background polling thread from CaseService
        caseService.startAutoQueuePoller();
    }

    private void initUI() {
        JPanel topPanel = new JPanel(new FlowLayout());
        JButton btnAddCase = new JButton("Add Case");
        JButton btnAssignCase = new JButton("Assign Case");
        JButton btnSortPriority = new JButton("Sort by Priority");
        JButton btnRefresh = new JButton("Refresh Data");

        topPanel.add(btnAddCase);
        topPanel.add(btnAssignCase);
        topPanel.add(btnSortPriority);
        topPanel.add(btnRefresh);

        btnAddCase.addActionListener(e -> new AddCaseForm().setVisible(true));
        btnAssignCase.addActionListener(e -> new AssignCaseForm().setVisible(true));
        btnRefresh.addActionListener(e -> loadCases());
        
        btnSortPriority.addActionListener(e -> {
            List<Case> sorted = caseService.getSortedCasesByPriority();
            updateTableData(sorted);
        });

        tableModel = new DefaultTableModel(new String[]{"ID", "Crime Type", "Location", "Priority", "Status", "Officer ID"}, 0);
        caseTable = new JTable(tableModel);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(caseTable), BorderLayout.CENTER);
    }

    private void loadCases() {
        List<Case> cases = caseService.getAllCases();
        updateTableData(cases);
    }

    private void updateTableData(List<Case> cases) {
        tableModel.setRowCount(0);
        if (cases != null) {
            for (Case c : cases) {
                tableModel.addRow(new Object[]{
                    c.getId(), c.getCrimeType(), c.getLocation(), c.getPriority(), c.getStatus(), c.getAssignedOfficerId()
                });
            }
        }
    }
}
