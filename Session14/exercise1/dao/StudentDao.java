package Session14.exercise1.dao;

import Session14.exercise1.database.ConnectionDB;
import Session14.exercise1.model.Student;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class StudentDao {
    public void addStudents(List<Student> list) {
        Connection conn = ConnectionDB.connectDatabase();
        try (CallableStatement call = conn.prepareCall("{call add_student(?,?)}")){
            conn.setAutoCommit(false);
            for (Student student : list){
                call.setString(1,student.getName());
                call.setInt(2,student.getAge());
                call.executeUpdate();
            }
            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
            try {
                conn.rollback();
                System.out.println("Thêm sinh viên thất bại! Rollback");
            } catch (SQLException rollbackEx) {
                rollbackEx.printStackTrace();
            }
        } finally {
            ConnectionDB.disconnectDatabase(conn);
        }
    }
}
