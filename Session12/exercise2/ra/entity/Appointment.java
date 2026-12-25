package Session12.exercise2.ra.entity;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;

public class Appointment {
    // STRICT để không nhận ngày sai như 31/02/2026
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private String appointmentId;
    private String patientName;
    private String phoneNumber;
    private LocalDate appointmentDate;
    private String doctor;

    public Appointment() {
    }

    public Appointment(String appointmentId, String patientName, String phoneNumber,
                       LocalDate appointmentDate, String doctor) {
        this.appointmentId = appointmentId;
        this.patientName = patientName;
        this.phoneNumber = phoneNumber;
        this.appointmentDate = appointmentDate;
        this.doctor = doctor;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getDoctor() {
        return doctor;
    }

    public void setDoctor(String doctor) {
        this.doctor = doctor;
    }

    public void inputData(Scanner scanner) {
        inputId(scanner);
        inputPatientName(scanner);
        inputPhoneNumber(scanner);
        inputDate(scanner);
        inputDoctor(scanner);
    }

    public void inputId(Scanner scanner) {
        while (true) {
            System.out.print("Nhập mã lịch hẹn (6 ký tự): ");
            String id = scanner.nextLine().trim();
            if (id.length() == 6) {
                this.appointmentId = id;
                break;
            }
            System.out.println("Lỗi: Mã lịch hẹn phải gồm đúng 6 ký tự!");
        }
    }

    public void inputPatientName(Scanner scanner) {
        while (true) {
            System.out.print("Nhập tên bệnh nhân: ");
            String name = scanner.nextLine().trim();
            if (name.length() >= 10 && name.length() <= 50) {
                this.patientName = name;
                break;
            }
            System.out.println("Lỗi: Tên bệnh nhân phải từ 10 đến 50 ký tự!");
        }
    }

    public void inputPhoneNumber(Scanner scanner) {
        while (true) {
            System.out.print("Nhập số điện thoại: ");
            String phone = scanner.nextLine().trim();
            // Di động Việt Nam: bắt đầu bằng 03, 05, 07, 08, 09 (hoặc +84) và đủ 10 số
            if (phone.matches("(0|\\+84)[35789][0-9]{8}")) {
                this.phoneNumber = phone;
                break;
            }
            System.out.println("Lỗi: Số điện thoại di động không hợp lệ!");
        }
    }

    public void inputDate(Scanner scanner) {
        while (true) {
            System.out.print("Nhập ngày hẹn khám (dd/MM/yyyy): ");
            try {
                this.appointmentDate = LocalDate.parse(scanner.nextLine().trim(), FORMATTER);
                break;
            } catch (DateTimeParseException e) {
                System.out.println("Lỗi: Ngày không hợp lệ, hãy nhập theo dạng dd/MM/yyyy!");
            }
        }
    }

    public void inputDoctor(Scanner scanner) {
        while (true) {
            System.out.print("Nhập bác sĩ phụ trách: ");
            String value = scanner.nextLine().trim();
            if (value.length() > 0 && value.length() <= 200) {
                this.doctor = value;
                break;
            }
            System.out.println("Lỗi: Tên bác sĩ không được để trống và tối đa 200 ký tự!");
        }
    }

    @Override
    public String toString() {
        return "Mã: " + appointmentId
                + " | Bệnh nhân: " + patientName
                + " | SĐT: " + phoneNumber
                + " | Ngày hẹn: " + appointmentDate.format(FORMATTER)
                + " | Bác sĩ: " + doctor;
    }
}
