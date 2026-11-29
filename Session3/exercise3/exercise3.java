package Session3.exercise3;

import java.util.Scanner;

public class exercise3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int select = 0;
        int salary = 0;
        int count = 0;
        int maxSalary = 0;
        int minSalary = 500000000;
        int avgSalary = 0;
        int totalSalary = 0;
        long totalBonus = 0;
        long pasenBonus = 0;


        do {
            System.out.println("========= MENU ==========");
            System.out.println("1. Nhập lương nhân viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Tính tổng tiền thưởng nhân viên");
            System.out.println("4. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            if (sc.hasNextInt()) {
                select = sc.nextInt();

                switch (select) {
                    case 1 :
                        System.out.println("--- Nhập lương nhân viên (-nhập -1 để kết thúc) ---");
                        boolean isSalary = true;

                        do {
                            if (!isSalary){
                                System.err.println("Lương không hợp lệ. Nhập lại.");
                                isSalary = true;
                            }

                            System.out.print("Nhập lương: ");
                            salary = sc.nextInt();

                            if (salary < 0 || salary >500000000 ) {
                                isSalary = false;
                                continue;
                            } else if (salary < 5000000) {
                                pasenBonus = 5;
                                System.out.println("Phân loại: Thấp");
                            } else if (salary < 15000000) {
                                pasenBonus = 10;
                                System.out.println("Phân loại: Trung bình");
                            } else if (salary < 50000000) {
                                pasenBonus = 15;
                                System.out.println("Phân loại: Khá");
                            } else {
                                pasenBonus = salary > 100000000 ? 25 : 20;
                                System.out.println("Phân loại: Cao");
                            }

                            count++;
                            totalSalary += salary;
                            avgSalary = totalSalary /count;
                            maxSalary = Math.max(maxSalary,salary);
                            minSalary = Math.min(minSalary,salary);

                            totalBonus += salary*pasenBonus/100;

                        } while (salary != -1);
                        break;

                    case 2 :
                        if (count == 0) {
                            System.out.println("Chưa có dữ liệu");
                            continue;
                        }
                        System.out.println("--- Thống kê ---");
                        System.out.printf("Số nhân viên: %,d%n",count);
                        System.out.printf("Tổng lương: %,d VND%n",totalSalary);
                        System.out.printf("Lương trung bình: %,d VND%n",avgSalary);
                        System.out.printf("Lương cao nhất: %,d VND%n",maxSalary);
                        System.out.printf("Lương thấp nhất: %,d VND%n",minSalary);
                        break;
                    case 3 :
                        System.out.println("--- Tính tổng số tiền thưởng nhân viên ---");
                        System.out.printf("Tổng tiền thưởng nhân viên: %,d VND%n",totalBonus);
                        break;
                    case 4 :
                        System.out.println("Kết thúc chương trình.");
                        System.exit(0);
                        break;
                    default:
                        System.err.println("Nhập sai lựa chọn");
                }

            } else {
                System.err.println("Input không phù hợp !");
                sc.nextLine();

            }
        } while (select != 4);

    }
}
