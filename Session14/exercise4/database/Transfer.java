package Session14.exercise4.database;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class Transfer {
    public void transfer_funds (int transfer_id, int recept_id, double balance) {
        Connection conn = ConnectionDB.connection();
        try (CallableStatement call = conn.prepareCall("{call transfer_funds(?,?,?,?)}")){
            conn.setAutoCommit(false);
            call.setInt(1,transfer_id);
            call.setInt(2,recept_id);
            call.setBigDecimal(3,new BigDecimal(balance));
            call.registerOutParameter(4, Types.VARCHAR);
            int rs = call.executeUpdate();
            conn.commit();
            String message = call.getString(4);
            System.out.println(message);
        } catch (SQLException e) {
            try {
                conn.rollback();
            } catch (SQLException ex) {
                System.err.println("Rollback, chuyển tiền thất bại");;
            }
            System.out.println(e.getMessage());
        } finally {
            ConnectionDB.closeConnection(conn);
        }
    }
}
