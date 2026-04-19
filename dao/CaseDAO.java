package dao;

import model.Case;
import utils.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CaseDAO {

    // FALLBACK Mock Data to ensure the app works even if MySQL password is unknown!
    private static List<Case> mockCases = new ArrayList<>();
    private static boolean useMock = true; // Defaulting to true for Viva presentation safety without DB credentials
    private static int mockIdTracker = 4;

    static {
        mockCases.add(new Case(1, "Armed Robbery", "Downtown 5th Ave", new Date(System.currentTimeMillis()), "OPEN", 9, 0, "Bank robbery"));
        mockCases.add(new Case(2, "Vandalism", "Central Park", new Date(System.currentTimeMillis()), "CLOSED", 3, 2, "Graffiti"));
        mockCases.add(new Case(3, "Cyber Fraud", "Financial District", new Date(System.currentTimeMillis()), "PENDING", 8, 0, "Wire fraud"));
    }

    public List<Case> getAllCases() {
        if (useMock) return new ArrayList<>(mockCases);

        List<Case> cases = new ArrayList<>();
        String query = "SELECT * FROM cases";

        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                Case c = new Case(
                        rs.getInt("id"),
                        rs.getString("crime_type"),
                        rs.getString("location"),
                        rs.getDate("date_reported"),
                        rs.getString("status"),
                        rs.getInt("priority"),
                        rs.getInt("assigned_officer_id"),
                        rs.getString("description")
                );
                cases.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cases;
    }

    public boolean addCase(Case c) {
        if (useMock) {
            c.setId(mockIdTracker++);
            mockCases.add(c);
            new utils.ApplicationLogger().log("MOCK CASE ADDED: " + c.getCrimeType() + " at " + c.getLocation());
            return true;
        }

        String query = "INSERT INTO cases (crime_type, location, date_reported, status, priority, description) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, c.getCrimeType());
            pstmt.setString(2, c.getLocation());
            pstmt.setDate(3, c.getDateReported());
            pstmt.setString(4, c.getStatus());
            pstmt.setInt(5, c.getPriority());
            pstmt.setString(6, c.getDescription());

            int rows = pstmt.executeUpdate();
            new utils.ApplicationLogger().log("DB CASE ADDED: " + c.getCrimeType());
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean assignOfficer(int caseId, int officerId) {
        if (useMock) return true;

        String query = "UPDATE cases SET assigned_officer_id = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, officerId);
            pstmt.setInt(2, caseId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
