package SessionTest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectDB {

    // DRIVER
    private static final String DRIVER ="com.mysql.cj.jdbc.Driver";
    // URL
    private static final String URL = "jdbc:mysql://localhost:3306/exercise?createDatabaseIfNotExist";
    // USERNAME
    private static final String USER = "root";
    // PASSWORD
    private static final String PASSWORD = "Kooyama019";

    public static Connection ConnectionDB () {
        try {
            // nếu chưa add thư viện thì sẽ báo lỗi
            Class.forName(DRIVER);

            // có thể xảy ra lỗi nếu URL , USER , PASSWORD sai
            return DriverManager.getConnection(URL,USER,PASSWORD);

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
