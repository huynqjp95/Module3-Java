package Session12.exercise1.ra.business;



import Session12.exercise1.ra.entity.Product;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class ProductBusiness {
    private ArrayList<Product> products = new ArrayList<>();

    // 1. Thêm sản phẩm
    public void addProduct(Scanner scanner) {
        Product product = new Product();
        product.inputData(scanner);
        while (isDuplicateName(product.getProductName(), product.getProductId())) {
            System.out.println("Lỗi: Tên sản phẩm đã tồn tại!");
            product.inputName(scanner);
        }
        products.add(product);
        System.out.println("Thêm sản phẩm thành công!");
    }

    // 2. Hiển thị danh sách
    public void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống!");
            return;
        }
        for (Product product : products) {
            System.out.println(product);
        }
    }

    // 3. Cập nhật sản phẩm theo mã
    public void updateProduct(Scanner scanner) {
        int id = inputId(scanner);
        Product product = findById(id);
        if (product == null) {
            System.out.println("Không tìm thấy sản phẩm có mã " + id);
            return;
        }

        System.out.println("Thông tin hiện tại: " + product);
        String oldName = product.getProductName();
        product.inputName(scanner);
        while (isDuplicateName(product.getProductName(), id)) {
            System.out.println("Lỗi: Tên sản phẩm đã tồn tại! (tên cũ: " + oldName + ")");
            product.inputName(scanner);
        }
        product.inputPrice(scanner);
        product.inputCategory(scanner);
        product.inputQuantity(scanner);
        System.out.println("Cập nhật thành công!");
    }

    // 4. Xóa sản phẩm theo mã
    public void deleteProduct(Scanner scanner) {
        int id = inputId(scanner);
        Product product = findById(id);
        if (product == null) {
            System.out.println("Không tìm thấy sản phẩm có mã " + id);
            return;
        }
        products.remove(product);
        System.out.println("Xóa thành công!");
    }

    // 5. Tìm kiếm theo tên
    public void searchByName(Scanner scanner) {
        System.out.print("Nhập từ khóa cần tìm: ");
        String keyword = scanner.nextLine().trim().toLowerCase();
        boolean found = false;
        for (Product product : products) {
            if (product.getProductName().toLowerCase().contains(keyword)) {
                System.out.println(product);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy sản phẩm nào!");
        }
    }

    // 6. Sắp xếp theo giá tăng dần
    public void sortByPrice() {
        Collections.sort(products, new Comparator<Product>() {
            @Override
            public int compare(Product p1, Product p2) {
                return Float.compare(p1.getPrice(), p2.getPrice());
            }
        });
        System.out.println("Đã sắp xếp theo giá tăng dần:");
        displayProducts();
    }

    // 7. Sắp xếp theo số lượng giảm dần
    public void sortByQuantity() {
        Collections.sort(products, new Comparator<Product>() {
            @Override
            public int compare(Product p1, Product p2) {
                return Integer.compare(p2.getQuantity(), p1.getQuantity());
            }
        });
        System.out.println("Đã sắp xếp theo số lượng giảm dần:");
        displayProducts();
    }

    private int inputId(Scanner scanner) {
        while (true) {
            System.out.print("Nhập mã sản phẩm: ");
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Mã sản phẩm phải là số nguyên!");
            }
        }
    }

    private Product findById(int id) {
        for (Product product : products) {
            if (product.getProductId() == id) {
                return product;
            }
        }
        return null;
    }

    // Kiểm tra trùng tên, bỏ qua sản phẩm có mã đang xét
    private boolean isDuplicateName(String name, int id) {
        for (Product product : products) {
            if (product.getProductId() != id && product.getProductName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }
}

