package service;

import algorithms.Graph;
import dao.CriminalDAO;
import model.Criminal;

import java.util.List;

public class CriminalService {

    private CriminalDAO criminalDAO;
    private Graph graph;

    public CriminalService() {
        this.criminalDAO = new CriminalDAO();
        this.graph = new Graph();
        buildNetwork();
    }

    public List<Criminal> getAllCriminals() {
        return criminalDAO.getAllCriminals();
    }

    // Builds our algorithm Graph from the database relation edge list
    private void buildNetwork() {
        List<int[]> connections = criminalDAO.getConnections();
        for (int[] edge : connections) {
            graph.addEdge(edge[0], edge[1]);
        }
    }

    public boolean areCriminalsConnected(int criminalA_Id, int criminalB_Id) {
        return graph.hasConnectionBFS(criminalA_Id, criminalB_Id);
    }
}
