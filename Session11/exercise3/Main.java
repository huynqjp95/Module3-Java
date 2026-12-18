package Session11.exercise3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Manager manager = new Manager();
        String choice;
        while (true) {
            choice = InputData.inputString(sc, "Nhập tên người gửi ('exit' để thoát)");
            if ("exit".equalsIgnoreCase(choice)) break;
            String content = InputData.inputString(sc, "Nhập nội dung tin nhắn: ");
            Message newMesage = new Message(choice,content);
            manager.addMessage(newMesage);
            choice = InputData.inputString(sc,"Nhập 'history' để xem lịch sử, hoặc 'filter' để lọc tin nhắn theo người gủi, hoặc 'date' để lọc theo ngày:");
            if ("history".equalsIgnoreCase(choice)) {
                System.out.println("Lịch sử chat: ");
                manager.displayMessage();
            } else if ("filter".equalsIgnoreCase(choice)) {
                String senderName = InputData.inputString(sc, "Nhập tên người gửi:");
                manager.filterBySender(senderName);
            } else if ("date".equalsIgnoreCase(choice)) {
                do {
                    choice = InputData.inputString(sc, "Nhập ngày (dd-MM-yyyy)");
                } while (!manager.filterByDate(choice));

            }
        }
        System.out.println("Thoát chương trình");

    }
}
