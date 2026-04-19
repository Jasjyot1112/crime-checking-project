package algorithms;

import model.Case;

import java.util.PriorityQueue;

/**
 * Priority Queue Data Structure. 
 * Relies on the Comparable interface implementation in the Case model.
 * High priority -> Gets popped first.
 */
public class PriorityQueueSystem {

    private PriorityQueue<Case> pq;

    public PriorityQueueSystem() {
        // Case implements Comparable, so it automatically sorts based on Priority (descending)
        this.pq = new PriorityQueue<>();
    }

    public void addHighPriorityCase(Case c) {
        pq.offer(c);
        System.out.println("Priority Case ID " + c.getId() + " added to queue.");
    }

    public Case processNextPriorityCase() {
        if (!pq.isEmpty()) {
            return pq.poll();
        }
        System.out.println("No priority cases pending.");
        return null;
    }
    
    public int getQueueSize() {
        return pq.size();
    }
}
