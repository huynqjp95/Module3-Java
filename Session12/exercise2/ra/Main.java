package Session12.exercise2.ra;


import Session12.exercise2.ra.business.AppointmentBusiness;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AppointmentBusiness business = new AppointmentBusiness();

        while (true) {
            System.out.println("\n*********************QUẢN LÝ LỊCH HẸN********************");
            System.out.println("1. Thêm lịch hẹn");
            System.out.println("2. Hiển thị danh sách lịch hẹn");
            System.out.println("3. Tìm kiếm lịch hẹn theo tên bệnh nhân");
            System.out.println("4. Cập nhật lịch hẹn theo mã lịch hẹn");
            System.out.println("5. Xóa lịch hẹn theo mã lịch hẹn");
            System.out.println("6. Thống kê");
            System.out.println("7. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            switch (scanner.nextLine().trim()) {
                case "1":
                    business.addAppointment(scanner);
                    break;
                case "2":
                    business.displayAppointments();
                    break;
                case "3":
                    business.searchByPatientName(scanner);
                    break;
                case "4":
                    business.updateAppointment(scanner);
                    break;
                case "5":
                    business.deleteAppointment(scanner);
                    break;
                case "6":
                    business.showStatistics();
                    break;
                case "7":
                    System.out.println("Tạm biệt!");
                    return;
                default:
                    System.out.println("Lỗi: Vui lòng chọn từ 1 đến 7!");
            }
        }
    }
}
