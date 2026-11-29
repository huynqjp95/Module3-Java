package Session3.exercise1;

import java.util.Scanner;

public class exercise1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("========= NHẬP THÔNG TIN HÓA ĐƠN =======");
        System.out.print("Nhập họ và tên: ");
        String name = sc.nextLine();
        System.out.print("Nhập tên sản phẩm: ");
        String productName = sc.nextLine();
        System.out.print("Nhập giá sản phẩm: ");
        double price = sc.nextDouble();
        System.out.print("Nhập số lượng sản phẩm: ");
        int quantity = sc.nextInt();
        System.out.print("Bạn có thẻ thành viên không (true/false): ");
        boolean haveMembercard = sc.nextBoolean();

        double total_amount = quantity*price;
        double discount = haveMembercard ? total_amount*0.1 : 0;
        double tax = total_amount*0.08;
        System.out.println("============== HÓA ĐƠN =================");
        System.out.printf("Khách hàng: %s%n",name);
        System.out.printf("Sản phẩm: %s%n",productName);
        System.out.printf("Giá: %,.2f VND%n",price);
        System.out.printf("Số lượng: %d%n",quantity);
        System.out.printf("Thành tiền: %,.2f VND%n",total_amount);
        System.out.printf("Giảm giá thành viên (10%%): %,.2f VND%n",discount);
        System.out.printf("Tiền VAT (8%%): %,.2f VND%n",tax);
        System.out.printf("Tổng thanh toán: %,.2f VND%n",total_amount+tax-discount);
    }
}
