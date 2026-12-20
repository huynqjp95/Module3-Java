package Session13.exercise2.dao;

import Session13.exercise2.database.ConnectionDB;
import Session13.exercise2.model.InputData;
import Session13.exercise2.model.Student;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class studentDAO {


   public void displayStudents () {
       List<Student> list = new ArrayList<>();
       Connection conn = ConnectionDB.connectDatabase();
       String sql = "{call get_all_student()}";
       try {
           CallableStatement call = conn.prepareCall(sql);
           ResultSet rs = call.executeQuery();
           while (rs.next()){
               int id = rs.getInt("student_id");
               String name = rs.getString("full_name");
               LocalDate date = rs.getDate("date_of_birth").toLocalDate();
               String email = rs.getString("email");
               Student newStudent = new Student(id,name,date,email);
               list.add(newStudent);
           }
       } catch (SQLException e) {
           throw new RuntimeException("Lỗi truy vấn ",e);
       } finally {
           ConnectionDB.disconnectDatabase(conn);
       }
       if (list.isEmpty()){
           System.out.println("Không có sinh viên !");
       } else {
           list.forEach(System.out::println);
       }
   }

   public void addStudent (Scanner sc) {
       String name = InputData.inputString(sc,"Nhập tên sinh viên:");
       LocalDate birhdate = InputData.inputDate(sc,"Nhập ngày tháng năm sinh (dd-MM-yyyy");
       String email = InputData.inputString(sc,"Nhập email của sinh viên:");
       Connection conn = ConnectionDB.connectDatabase();
       String sql = "{call add_student(?,?,?)}";
       try {
           CallableStatement call = conn.prepareCall(sql);
           call.setString(1, name);
           call.setObject(2,birhdate);
           call.setString(3,email);
           boolean rs = call.executeUpdate() > 0;
           if (rs) {
               System.out.println("Thêm thành công sinh viên: "+name);
           } else {
               System.out.println("Thêm không thành công sinh viên: "+name);
           }
       } catch (SQLException e) {
           throw new RuntimeException("Lỗi add student ",e);
       } finally {
           ConnectionDB.disconnectDatabase(conn);
       }
   }

}
