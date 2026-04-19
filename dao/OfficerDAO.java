package dao;

import model.Officer;
import utils.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OfficerDAO {

    private static List<Officer> mockOfficers = new ArrayList<>();
    private static boolean useMock = true; // Fallback so Viva works dynamically

    static {
        mockOfficers.add(new Officer(1, "John Doe", "Inspector", 1, 5, 8.5));
        mockOfficers.add(new Officer(2, "Jane Smith", "Sergeant", 0, 2, 7.0));
        mockOfficers.add(new Officer(3, "Mike Johnson", "Captain", 0, 10, 9.2));
    }

    public List<Officer> getAllOfficers() {
        if (useMock) return new ArrayList<>(mockOfficers);
        
        List<Officer> officers = new ArrayList<>();
        String query = "SELECT * FROM officers";

        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                Officer o = new Officer(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("rank_title"),
                        rs.getInt("assigned_cases"),
                        rs.getInt("solved_cases"),
                        rs.getDouble("performance_score")
                );
                officers.add(o);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return officers;
    }
}
