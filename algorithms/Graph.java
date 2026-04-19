package algorithms;

import java.util.*;

/**
 * Demonstrates Graph Data Structure and BFS to find shortest connection between criminals.
 */
public class Graph {
    // Adjacency List for storing criminal network connections
    private Map<Integer, List<Integer>> adjList;

    public Graph() {
        adjList = new HashMap<>();
    }

    public void addEdge(int source, int destination) {
        adjList.putIfAbsent(source, new ArrayList<>());
        adjList.putIfAbsent(destination, new ArrayList<>());
        // Undirected graph (criminal association works both ways)
        adjList.get(source).add(destination);
        adjList.get(destination).add(source);
    }

    /**
     * Uses Breadth First Search to find degrees of separation between two criminals.
     */
    public boolean hasConnectionBFS(int startNode, int targetNode) {
        if (!adjList.containsKey(startNode) || !adjList.containsKey(targetNode)) {
            return false;
        }

        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        visited.add(startNode);
        queue.add(startNode);

        while (!queue.isEmpty()) {
            int current = queue.poll();

            if (current == targetNode) {
                return true;
            }

            for (Integer neighbor : adjList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        return false;
    }
}
