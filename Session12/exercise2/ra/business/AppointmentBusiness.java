package Session12.exercise2.ra.business;


import Session12.exercise2.ra.entity.Appointment;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class AppointmentBusiness {
    private List<Appointment> appointments = new ArrayList<>();

    // 1. Thêm lịch hẹn
    public void addAppointment(Scanner scanner) {
        Appointment appointment = new Appointment();
        appointment.inputId(scanner);
        while (findById(appointment.getAppointmentId()).isPresent()) {
            System.out.println("Lỗi: Mã lịch hẹn đã tồn tại!");
            appointment.inputId(scanner);
        }
        appointment.inputPatientName(scanner);
        appointment.inputPhoneNumber(scanner);
        appointment.inputDate(scanner);
        appointment.inputDoctor(scanner);
        appointments.add(appointment);
        System.out.println("Thêm lịch hẹn thành công!");
    }

    // 2. Hiển thị danh sách theo ngày hẹn tăng dần
    public void displayAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("Danh sách lịch hẹn trống!");
            return;
        }
        appointments.stream()
                .sorted(Comparator.comparing(Appointment::getAppointmentDate))
                .forEach(System.out::println);
    }

    // 3. Tìm kiếm theo tên bệnh nhân
    public void searchByPatientName(Scanner scanner) {
        System.out.print("Nhập tên bệnh nhân cần tìm: ");
        String keyword = scanner.nextLine().trim().toLowerCase();
        List<Appointment> result = appointments.stream()
                .filter(a -> a.getPatientName().toLowerCase().contains(keyword))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("Không tìm thấy lịch hẹn nào!");
        } else {
            result.forEach(System.out::println);
        }
    }

    // 4. Cập nhật theo mã lịch hẹn
    public void updateAppointment(Scanner scanner) {
        System.out.print("Nhập mã lịch hẹn cần cập nhật: ");
        String id = scanner.nextLine().trim();

        findById(id).ifPresentOrElse(
                appointment -> {
                    System.out.println("Thông tin hiện tại: " + appointment);
                    appointment.inputPatientName(scanner);
                    appointment.inputPhoneNumber(scanner);
                    appointment.inputDate(scanner);
                    appointment.inputDoctor(scanner);
                    System.out.println("Cập nhật thành công!");
                },
                () -> System.out.println("Không tìm thấy lịch hẹn có mã " + id)
        );
    }

    // 5. Xóa theo mã lịch hẹn
    public void deleteAppointment(Scanner scanner) {
        System.out.print("Nhập mã lịch hẹn cần xóa: ");
        String id = scanner.nextLine().trim();

        Optional<Appointment> found = findById(id);
        if (!found.isPresent()) {
            System.out.println("Không tìm thấy lịch hẹn có mã " + id);
            return;
        }

        System.out.println(found.get());
        while (true) {
            System.out.print("Bạn có chắc muốn xóa? (Y/N): ");
            String answer = scanner.nextLine().trim();
            if (answer.equalsIgnoreCase("Y")) {
                appointments.remove(found.get());
                System.out.println("Xóa thành công!");
                break;
            }
            if (answer.equalsIgnoreCase("N")) {
                System.out.println("Đã hủy xóa.");
                break;
            }
            System.out.println("Lỗi: Chỉ được nhập Y hoặc N!");
        }
    }

    // 6. Thống kê
    public void showStatistics() {
        System.out.println("Tổng số lịch hẹn: " + appointments.size());

        Map<String, Long> countByDoctor = appointments.stream()
                .collect(Collectors.groupingBy(Appointment::getDoctor, Collectors.counting()));

        countByDoctor.forEach((doctor, count) ->
                System.out.println("Bác sĩ " + doctor + ": " + count + " lịch hẹn"));
    }

    private Optional<Appointment> findById(String id) {
        return appointments.stream()
                .filter(a -> a.getAppointmentId().equalsIgnoreCase(id))
                .findFirst();
    }
}
