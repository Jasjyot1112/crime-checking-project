package algorithms;

import model.Case;

import java.util.HashMap;
import java.util.List;

/**
 * Demonstrates basic Searching algorithms (Binary Search & HashMap mapping).
 */
public class Searching {

    /**
     * Binary Search to find a case by ID (Assumes list is sorted by ID ascending)
     */
    public static Case binarySearchById(List<Case> cases, int caseId) {
        int left = 0, right = cases.size() - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int midId = cases.get(mid).getId();

            if (midId == caseId) {
                return cases.get(mid);
            }
            if (midId < caseId) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return null;
    }

    /**
     * HashMap for O(1) Case lookups.
     */
    public static HashMap<Integer, Case> buildCaseMap(List<Case> cases) {
        HashMap<Integer, Case> map = new HashMap<>();
        for (Case c : cases) {
            map.put(c.getId(), c);
        }
        return map;
    }
}
