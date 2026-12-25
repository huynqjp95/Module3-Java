package Session15.exercise1.bussiness;

import Session15.exercise1.database.ConnectionDB;
import Session15.exercise1.utities.Product;
import Session15.exercise1.utities.Validate;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProductManager {
    public void showProducts() {
        Connection conn = ConnectionDB.connection();
        List<Product> products = new ArrayList<>();
        try (CallableStatement call = conn.prepareCall("{call get_all_products()}")){
            ResultSet rs = call.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("product_id");
                String name = rs.getString("product_name");
                float price = rs.getFloat("product_price");
                String title = rs.getString("product_title");
                LocalDate date = rs.getDate("product_created").toLocalDate();
                String catalog = rs.getString("product_catalog");
                boolean status = rs.getBoolean("product_status");
                Product product = new Product(id,name,price,title,date,catalog,status);
                products.add(product);
            }
            if (products.isEmpty()){
                System.out.println("Chưa có danh sách sản phẩm !");
            } else {
                products.forEach(System.out::println);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn);
        }
    }

    public void addProduct(Scanner sc) {
        String name = Validate.validateString(sc,"Nhập tên sản phẩm: ");
        float price = Validate.validateFloat(sc,"Nhập giá sản phẩm:");
        String title = Validate.validateString(sc,"Nhập tiêu đề sản phẩm");
        String catalog = Validate.validateString(sc, "Nhập loại sản phẩm");

        Connection conn = ConnectionDB.connection();
        try (CallableStatement call = conn.prepareCall("{call add_product(?,?,?,?,?)}")){
            call.setString(1,name);
            call.setFloat(2,price);
            call.setString(3,title);
            call.setDate(4, Date.valueOf(LocalDate.now()));
            // call.setObject(4,LocalDate.now()); cách viết mới tương tự như trên
            call.setString(5,catalog);
            int rs = call.executeUpdate();
            if (rs >0) {
                System.out.println("Thêm thành công sản phẩm ");
            } else {
                System.out.println("Thêm sản phẩm thất bại");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn);
        }
    }

    public void updateProduct(Scanner sc) {
        Product product = getProductById(sc);
        if (product == null) {
            System.out.println("ID sản phẩm không tồn tại");
        } else {
            String name = Validate.validateString(sc,"Nhập tên sản phẩm mới:");
            float price = Validate.validateFloat(sc, "Nhập giá mới ");
            String title = Validate.validateString(sc, "Nhập title mới");
            LocalDate date = Validate.validateDate(sc, "Nhập ngày tạo ");
            String catalog = Validate.validateString(sc, "Nhập catalog sản phẩm");
            boolean status = Validate.validateBit(sc,"Nhập trạng thái sản phẩm");
           Connection conn = ConnectionDB.connection();
            try (CallableStatement call = conn.prepareCall("{call update_product_by_id(?,?,?,?,?,?,?)}")){
                call.setInt(1,product.getId());
                call.setString(2,name);
                call.setFloat(3,price);
                call.setString(4,title);
                call.setDate(5,Date.valueOf(date));
                call.setString(6,catalog);
                call.setBoolean(7,status);
                int rs = call.executeUpdate();
                if (rs>0) {
                    System.out.println("Update thành công!");
                } else {
                    System.out.println("Update thất bại");
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            } finally {
                ConnectionDB.closeConnection(conn);
            }

        }
    }

    public Product getProductById (Scanner sc) {
        Connection conn = ConnectionDB.connection();
        try (CallableStatement call = conn.prepareCall("{call get_product_by_id(?)}")) {
            call.setInt(1,Validate.validateInt(sc,"Nhập id sản phẩm "));
            ResultSet rs = call.executeQuery();
            if (rs.next()) {
                int id = rs.getInt("product_id");
                String name = rs.getString("product_name");
                float price = rs.getFloat("product_price");
                String title = rs.getString("product_title");
                LocalDate date = rs.getDate("product_created").toLocalDate();
                String catalog = rs.getString("product_catalog");
                boolean status = rs.getBoolean("product_status");
                return new Product(id,name,price,title,date,catalog,status);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn);
        }
        return null;
    }

    public void deleteProduct(Scanner sc) {
        Product product = getProductById(sc);
        if (product == null) {
            System.out.println("ID sản phẩm không tồn tại");
        } else {
            Connection conn = ConnectionDB.connection();
            try (CallableStatement call = conn.prepareCall("{call delete_product_by_id(?)}")) {
                call.setInt(1, product.getId());
                int rs = call.executeUpdate();
                if (rs > 0) {
                    System.out.println("Xóa thành công!");
                } else {
                    System.out.println("Xóa thất bại");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                ConnectionDB.closeConnection(conn);
            }
        }
    }

    public void searchProductByName(Scanner sc) {
        String keyword = Validate.validateString(sc, "Nhập tên sản phẩm cần tìm: ");
        Connection conn = ConnectionDB.connection();
        try (CallableStatement call = conn.prepareCall("{call get_product_by_product_name(?)}")) {
            call.setString(1, keyword);
            ResultSet rs = call.executeQuery();
            boolean found = false;
            while (rs.next()) {
                int id = rs.getInt("product_id");
                String name = rs.getString("product_name");
                float price = rs.getFloat("product_price");
                String title = rs.getString("product_title");
                LocalDate date = rs.getDate("product_created").toLocalDate();
                String catalog = rs.getString("product_catalog");
                boolean status = rs.getBoolean("product_status");
                Product product = new Product(id, name, price, title, date, catalog, status);
                System.out.println(product);
                found = true;
            }
            if (!found) {
                System.out.println("Không tìm thấy sản phẩm nào !");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn);
        }
    }

    public void sortProductsByPrice() {
        Connection conn = ConnectionDB.connection();
        try (CallableStatement call = conn.prepareCall("{call sort_products_by_price()}")) {
            ResultSet rs = call.executeQuery();
            boolean found = false;
            while (rs.next()) {
                int id = rs.getInt("product_id");
                String name = rs.getString("product_name");
                float price = rs.getFloat("product_price");
                String title = rs.getString("product_title");
                LocalDate date = rs.getDate("product_created").toLocalDate();
                String catalog = rs.getString("product_catalog");
                boolean status = rs.getBoolean("product_status");
                Product product = new Product(id, name, price, title, date, catalog, status);
                System.out.println(product);
                found = true;
            }
            if (!found) {
                System.out.println("Chưa có danh sách sản phẩm !");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn);
        }
    }

    public void countProductsByCatalog() {
        Connection conn = ConnectionDB.connection();
        try (CallableStatement call = conn.prepareCall("{call count_products_by_catalog()}")) {
            ResultSet rs = call.executeQuery();
            boolean found = false;
            while (rs.next()) {
                String catalog = rs.getString("product_catalog");
                int total = rs.getInt("total");
                System.out.println("Danh mục: " + catalog + " - Số lượng: " + total);
                found = true;
            }
            if (!found) {
                System.out.println("Chưa có danh sách sản phẩm !");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn);
        }
    }
}

