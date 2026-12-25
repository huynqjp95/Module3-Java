package Session12.exercise1.ra.entity;


import java.util.Scanner;

public class Product {
    private static int autoId = 1;

    private int productId;
    private String productName;
    private float price;
    private String category;
    private int quantity;

    public Product() {
    }

    public Product(int productId, String productName, float price, String category, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.category = category;
        this.quantity = quantity;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void inputData(Scanner scanner) {
        inputName(scanner);
        inputPrice(scanner);
        inputCategory(scanner);
        inputQuantity(scanner);
        // Mã sản phẩm tự tăng
        this.productId = autoId;
        autoId++;
    }

    public void inputName(Scanner scanner) {
        while (true) {
            System.out.print("Nhập tên sản phẩm: ");
            String name = scanner.nextLine().trim();
            if (name.length() >= 10 && name.length() <= 50) {
                this.productName = name;
                break;
            }
            System.out.println("Lỗi: Tên sản phẩm phải từ 10 đến 50 ký tự!");
        }
    }

    public void inputPrice(Scanner scanner) {
        while (true) {
            System.out.print("Nhập giá sản phẩm: ");
            try {
                float value = Float.parseFloat(scanner.nextLine());
                if (value > 0) {
                    this.price = value;
                    break;
                }
                System.out.println("Lỗi: Giá sản phẩm phải lớn hơn 0!");
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Giá sản phẩm phải là số!");
            }
        }
    }

    public void inputCategory(Scanner scanner) {
        while (true) {
            System.out.print("Nhập loại sản phẩm: ");
            String value = scanner.nextLine().trim();
            if (value.length() > 0 && value.length() <= 200) {
                this.category = value;
                break;
            }
            System.out.println("Lỗi: Loại sản phẩm không được để trống và tối đa 200 ký tự!");
        }
    }

    public void inputQuantity(Scanner scanner) {
        while (true) {
            System.out.print("Nhập số lượng tồn kho: ");
            try {
                int value = Integer.parseInt(scanner.nextLine());
                if (value >= 0) {
                    this.quantity = value;
                    break;
                }
                System.out.println("Lỗi: Số lượng phải lớn hơn hoặc bằng 0!");
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Số lượng phải là số nguyên!");
            }
        }
    }

    @Override
    public String toString() {
        return "Mã: " + productId
                + " | Tên: " + productName
                + " | Giá: " + price
                + " | Loại: " + category
                + " | Số lượng: " + quantity;
    }
}