import java.sql.Connection;
import java.sql.DriverManager;
public class TestDB {
    public static void main(String[] args) {
        try {
            Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/", "root", "");
            System.out.println("SUCCESS_NO_PASS");
        } catch (Exception e) {
            String msg = e.getMessage();
            if (msg.contains("Access denied")) {
                System.out.println("ACCESS_DENIED");
            } else {
                System.out.println("ERROR: " + msg);
            }
        }
    }
}
