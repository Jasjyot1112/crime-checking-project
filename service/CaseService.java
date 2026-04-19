package service;

import algorithms.PriorityQueueSystem;
import algorithms.QueueSystem;
import algorithms.Searching;
import algorithms.Sorting;
import dao.CaseDAO;
import model.Case;

import java.util.HashMap;
import java.util.List;

public class CaseService {

    private CaseDAO caseDAO;
    private QueueSystem standardQueue;
    private PriorityQueueSystem priorityQueue;

    public CaseService() {
        this.caseDAO = new CaseDAO();
        this.standardQueue = new QueueSystem();
        this.priorityQueue = new PriorityQueueSystem();
    }

    public List<Case> getAllCases() {
        return caseDAO.getAllCases();
    }

    public boolean addCase(Case c) {
        return caseDAO.addCase(c);
    }

    public boolean assignCase(int caseId, int officerId) {
        return caseDAO.assignOfficer(caseId, officerId);
    }

    public List<Case> getSortedCasesByPriority() {
        List<Case> cases = caseDAO.getAllCases();
        if (cases != null && !cases.isEmpty()) {
            Sorting.quickSortCasesByPriority(cases, 0, cases.size() - 1);
        }
        return cases;
    }

    public Case searchCaseById(int id) {
        List<Case> cases = caseDAO.getAllCases();
        HashMap<Integer, Case> caseMap = Searching.buildCaseMap(cases);
        return caseMap.get(id); // O(1) lookup
    }

    // Demonstrates Multithreading constraint (running queue allocations in background)
    public void startAutoQueuePoller() {
        Runnable poller = () -> {
            try {
                System.out.println("Auto Queue Poller thread started...");
                Thread.sleep(2000); // Wait 2s to simulate workload
                Case nextUrgent = priorityQueue.processNextPriorityCase();
                if (nextUrgent != null) {
                    System.out.println("ALERT: High Priority System Assignment needed for Case: " + nextUrgent.getId());
                } else {
                    Case nextNormal = standardQueue.dequeueCase();
                    if (nextNormal != null) {
                        System.out.println("Processing normal Case: " + nextNormal.getId());
                    }
                }
            } catch (InterruptedException e) {
                System.err.println("Thread interrupted: " + e.getMessage());
            }
        };
        new Thread(poller).start();
    }

    public void triageNewCase(Case c) {
        if (c.getPriority() >= 8) {
            priorityQueue.addHighPriorityCase(c);
        } else {
            standardQueue.enqueueCase(c);
        }
    }
}
