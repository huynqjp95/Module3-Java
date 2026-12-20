package Session14.exercise2.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {
    private static final String URL = "jdbc:mysql://localhost:3306/exercise";
    private static final String USER = "root";
    private static final String PASSWORD = "Kooyama019";
    public static Connection connectDatabase() {
        try {
            Connection conn = DriverManager.getConnection(URL,USER,PASSWORD);
            return conn;
        } catch (SQLException e) {
            throw new RuntimeException("MySQL - kết nối không thành công",e);
        }
    }

    public static void disconnectDatabase(Connection conn) {
        try {
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException("MySQL - kết nối không thành công",e);
        }
    }

}
