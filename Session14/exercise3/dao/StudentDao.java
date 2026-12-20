package Session14.exercise3.dao;

import Session14.exercise3.database.ConnectionDB;
import Session14.exercise3.model.InputData;
import Session14.exercise3.model.Student;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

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
    public void deleteStudentByAge (Scanner sc) {
        int age = InputData.inputInt(sc, "Nhập số tuổi để xóa những student có tuổi nhỏ hơn:");
        Connection conn = ConnectionDB.connectDatabase();
        try (CallableStatement call = conn.prepareCall("{call delete_students_by_age(?)}")){
            conn.setAutoCommit(false);
            call.setInt(1,age);
            int rs = call.executeUpdate();
            if (rs == 0){
                System.out.println("Không có học sinh nào nhỏ hơn "+age+" tuổi");
            } else {
                System.out.println("Đã xóa "+rs+" học sinh nhỏ hơn "+age+" tuổi");
            }
            conn.commit();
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
