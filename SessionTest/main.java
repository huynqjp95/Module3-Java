package SessionTest;

import com.mysql.cj.jdbc.Driver;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {

//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            Connection cnn = DriverManager.getConnection("jdbc:mysql://localhost:3306/testDatabase?createDatabaseIfNotExist=true","root","Kooyama019");
//            if (cnn != null) {
//                System.out.println("Ket noi thanh cong");
//            } else {
//                System.out.println("Ket noi that bai");
//            }
//        } catch (ClassNotFoundException | SQLException e) {
//            throw new RuntimeException(e);
//        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/exercise","root","Kooyama019");
            Scanner sc = new Scanner(System.in);
            System.out.print("Nhap ten: ");
            String name = sc.nextLine();
            System.out.print("Nhap tuoi: ");
            int age = Integer.parseInt(sc.nextLine());

            String sql = "{call insert_customer(?,?)}";
            CallableStatement call = con.prepareCall(sql);
            call.setString(1,name);
            call.setInt(2,age);

            call.executeUpdate();
            System.out.println("Them mới thành công !!");


        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }

    }
}