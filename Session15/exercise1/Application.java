package Session15.exercise1;

import Session15.exercise1.bussiness.ProductManager;
import Session15.exercise1.utities.Validate;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductManager manager = new ProductManager();

        while (true) {
            System.out.println("********************PRODUCT MANAGEMENT****************");
            System.out.println("1. Danh sách sản phẩm");
            System.out.println("2. Thêm mới sản phẩm");
            System.out.println("3. Cập nhật sản phẩm");
            System.out.println("4. Xóa sản phẩm");
            System.out.println("5. Tìm kiếm sản phẩm theo tên sản phẩm");
            System.out.println("6. Sắp xếp sản phẩm theo giá tăng dần");
            System.out.println("7. Thống kê số lượng sản phẩm theo danh mục");
            System.out.println("8. Thoát");

            int choice = Validate.validateInt(sc, "Nhập lựa chọn của bạn: ");

            switch (choice) {
                case 1:
                    manager.showProducts();
                    break;
                case 2:
                    manager.addProduct(sc);
                    break;
                case 3:
                    manager.updateProduct(sc);
                    break;
                case 4:
                    manager.deleteProduct(sc);
                    break;
                case 5:
                    manager.searchProductByName(sc);
                    break;
                case 6:
                    manager.sortProductsByPrice();
                    break;
                case 7:
                    manager.countProductsByCatalog();
                    break;
                case 8:
                    System.out.println("Đã thoát chương trình!");
                    return;
                default:
                    System.out.println("Vui lòng chọn từ 1 đến 8 !");
            }
        }
    }
}
