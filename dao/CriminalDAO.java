package dao;

import model.Criminal;
import utils.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CriminalDAO {

    private static List<Criminal> mockCriminals = new ArrayList<>();
    private static List<int[]> mockConnections = new ArrayList<>();
    private static boolean useMock = true; // Fallback so Graph Algorithm works in Viva

    static {
        mockCriminals.add(new Criminal(1, "Tom Hacker", "Cyber Crimes", 3));
        mockCriminals.add(new Criminal(2, "Burglar Bill", "Multiple B&E", 1));
        mockCriminals.add(new Criminal(3, "Arson Andy", "Arson", 0));
        mockConnections.add(new int[]{1, 2}); // Tom knows Bill
        mockConnections.add(new int[]{2, 3}); // Bill knows Andy
    }

    public List<Criminal> getAllCriminals() {
        if (useMock) return new ArrayList<>(mockCriminals);

        List<Criminal> criminals = new ArrayList<>();
        String query = "SELECT * FROM criminal_records";

        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                Criminal c = new Criminal(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("crime_history"),
                        rs.getInt("associated_case_id")
                );
                criminals.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return criminals;
    }

    public List<int[]> getConnections() {
        if (useMock) return new ArrayList<>(mockConnections);

        List<int[]> connections = new ArrayList<>();
        String query = "SELECT * FROM criminal_connections";

        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                int[] edge = {rs.getInt("criminal_a_id"), rs.getInt("criminal_b_id")};
                connections.add(edge);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return connections;
    }
}
