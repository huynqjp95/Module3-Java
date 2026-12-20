package Session13.exercise4.dao;

import Session13.exercise4.database.ConnectionDB;
import Session13.exercise4.model.InputData;
import Session13.exercise4.model.Student;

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

   public Student findById(int studentId){
       Connection conn = ConnectionDB.connectDatabase();
       try {
           CallableStatement call = conn.prepareCall("{call find_student_by_id(?)}");
           call.setInt(1,studentId);
           ResultSet rs = call.executeQuery();
           if (!rs.next()) {
               System.out.println("Sinh viên ID "+studentId+" không tồn tại");
               return null;
           } else {
               int id = rs.getInt("student_id");
               String name = rs.getString("full_name");
               LocalDate date = rs.getDate("date_of_birth").toLocalDate();
               String email = rs.getString("email");
               return  new Student(id,name,date,email);
           }
       } catch (SQLException e) {
           throw new RuntimeException(e);
       } finally {
           ConnectionDB.disconnectDatabase(conn);
       }
   }

   public void updateStudent (Scanner sc) {
       // cần cải thiện : nhập data trước khi mở kết nối với database
       // vì khi nhập lâu thì thời gian kết nối lâu ảnh hưởng hiệu suất
       int updateId = InputData.inputInt(sc, "Nhập ID sinh viên muốn update");
       Student student = findById(updateId);
       if (student== null) return;
       Connection conn = ConnectionDB.connectDatabase();
       try {
           CallableStatement call = conn.prepareCall("{call update_student(?,?,?,?)}");
           call.setInt(1,updateId);
           call.setString(2,InputData.inputString(sc,"Nhập tên mới : "));
           call.setObject(3,InputData.inputDate(sc,"Nhập ngày sinh mới (dd-MM-yyyy):"));
           // có thể lỗi vì nếu nhập email mới trùng với email có sẵn với tính chất unique của trường email
           // trong database sẽ lỗi SQLException
           call.setString(4,InputData.inputString(sc,"Nhập email mới:"));
           if (call.executeUpdate()>0){
               System.out.println("Update thành công sinh viên");
           } else {
               System.out.println("Update thất bại");
           };
       } catch (SQLException e) {
           // mã lỗi 1062 là Duplicate entry của mySql
           if (e.getErrorCode() == 1062) {
               System.out.println("Email đã tồn tại, vui lòng chọn email khác");
           } else {
               throw new RuntimeException("Update date failed",e);
           }
       } finally {
           ConnectionDB.disconnectDatabase(conn);
       }
   }

   public Student deleteStudent (Scanner sc) {
       int deleteId = InputData.inputInt(sc,"Nhập ID muốn xóa: ");
       Student student = findById(deleteId);
       if (student == null) return null;

       // viêt với try-with-resources auto đóng kết nối database à callableStatement
       try (Connection conn = ConnectionDB.connectDatabase();
       CallableStatement call = conn.prepareCall("{call delete_student(?)}"))
       {
           call.setInt(1,deleteId);
           call.executeUpdate();
           System.out.println("Delete thành công ");
           return student;
       } catch (SQLException e) {
           throw new RuntimeException("Delete exception: ",e);
       }
   }

   public List<Student> searchStudentByName (Scanner sc) {
       List<Student> list = new ArrayList<>();
       String search = InputData.inputString(sc, "Nhập tên sinh viên muốn tìm:");
       Connection conn = ConnectionDB.connectDatabase();
       try {
           CallableStatement call = conn.prepareCall("{call find_student_by_name(?)}");
           call.setString(1,search);
           ResultSet rs = call.executeQuery();
           while (rs.next()) {
               int id = rs.getInt("student_id");
               String name = rs.getString("full_name");
               LocalDate date = rs.getDate("date_of_birth").toLocalDate();
               String email = rs.getString("email");
               Student student = new Student(id,name,date,email);
               list.add(student);
           }
           if (list.isEmpty()) {
               System.out.println("Không có sinh viên tên: "+search);
           } else {
               list.forEach(System.out::println);
           }
           return list;
       } catch (SQLException e) {
           throw new RuntimeException(e);
       } finally {
           ConnectionDB.disconnectDatabase(conn);
       }
   }

}
