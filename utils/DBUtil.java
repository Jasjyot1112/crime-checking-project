package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBUtil handles the database connectivity using JDBC.
 * It strictly demonstrates File I/O (if we used a config file, though here hardcoded for simplicity)
 * and Exception Handling as required.
 */
public class DBUtil {

    private static final String URL = "jdbc:mysql://localhost:3306/crime_management";
    private static final String USER = "root";
    // Adjust password if necessary on your local MySQL server
    private static final String PASSWORD = ""; 

    /**
     * Obtains a connection to the database.
     * @return Connection object
     * @throws SQLException if a database access error occurs
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Explicitly load the MySQL driver (optional in newer JDBC but good for Servlets)
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL Driver not found! " + e.getMessage());
        }
        
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
