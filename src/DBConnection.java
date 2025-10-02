import java.sql.*;

public class DBConnection {
    private static Connection conn = null;
    public static Connection getConnection() {
        if (conn == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/expense_tracker", "root", "Varad25@");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return conn;
    }
}
