package Session13.exercise2.database;


import Session10.exericse3.User;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {
    private static final String URL = "jdbc:mysql://localhost:3306/exercise";
    private static final String USER = "root";
    private static final String PASSWORD = "pass";

    public static Connection connectDatabase() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");  // khong can viet cung duoc
            return DriverManager.getConnection(URL, USER,PASSWORD);

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException("MySQL - kết nối thất bại: ",e);
        }
    }
    public static void disconnectDatabase (Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                throw new RuntimeException("MySQL - kết nối thất bại: ",e);
            }
        }
    }

}
