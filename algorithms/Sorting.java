package algorithms;

import model.Case;
import java.util.List;

/**
 * Demonstrates QuickSort to sort cases by priority (descending order).
 */
public class Sorting {

    public static void quickSortCasesByPriority(List<Case> cases, int low, int high) {
        if (low < high) {
            int pi = partition(cases, low, high);
            quickSortCasesByPriority(cases, low, pi - 1);
            quickSortCasesByPriority(cases, pi + 1, high);
        }
    }

    private static int partition(List<Case> cases, int low, int high) {
        int pivot = cases.get(high).getPriority();
        int i = (low - 1);

        for (int j = low; j < high; j++) {
            // Sort by priority descending
            if (cases.get(j).getPriority() > pivot) {
                i++;
                Case temp = cases.get(i);
                cases.set(i, cases.get(j));
                cases.set(j, temp);
            }
        }

        Case temp = cases.get(i + 1);
        cases.set(i + 1, cases.get(high));
        cases.set(high, temp);

        return i + 1;
    }
}
