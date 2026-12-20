package Session14.exercise2.dao;

import Session14.exercise2.database.ConnectionDB;
import Session14.exercise2.model.Student;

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

    public void updateStudent(Student student) {
        Connection conn = ConnectionDB.connectDatabase();
        try (CallableStatement call = conn.prepareCall("{call update_student(?,?,?)}")){
            conn.setAutoCommit(false);
            call.setInt(1,student.getId());
            call.setString(2,student.getName());
            call.setInt(3,student.getAge());
            call.executeUpdate(); // chưa sử lý nếu id của sinh viên không có trong database
            conn.commit();
            System.out.println("Update sinh viên thành công");
        } catch (SQLException e) {
            try {
                conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            ConnectionDB.disconnectDatabase(conn);
        }
    }
}
