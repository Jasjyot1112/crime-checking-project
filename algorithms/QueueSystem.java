package algorithms;

import model.Case;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Standard Queue Data Structure to handle sequential case assignments.
 */
public class QueueSystem {

    private Queue<Case> caseQueue;

    public QueueSystem() {
        this.caseQueue = new LinkedList<>();
    }

    // Add case to queue
    public void enqueueCase(Case c) {
        caseQueue.add(c);
        System.out.println("Enqueued Case ID: " + c.getId() + " for standard processing.");
    }

    // Remove case from queue for allocation
    public Case dequeueCase() {
        if (!caseQueue.isEmpty()) {
            return caseQueue.poll();
        }
        System.out.println("No standard cases pending.");
        return null;
    }
    
    public int getQueueSize() {
        return caseQueue.size();
    }
}
