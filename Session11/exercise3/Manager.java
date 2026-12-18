package Session11.exercise3;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Manager {
    private List<Message> messages;

    private static final DateTimeFormatter DATE_DTF = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public Manager() {
        this.messages = new ArrayList<>();
    }

    public List<Message> getMessages() {
        return messages;
    }

    public void setMessages(List<Message> messages) {
        this.messages = messages;
    }

    public void addMessage (Message message){
        this.messages.add(message);
    }

    public void displayMessage() {
        this.messages.forEach(System.out::println);
    }

    public boolean isEmpty(){
        return this.messages.isEmpty();
    }

    public void filterBySender (String sen){
        this.messages.stream()
                .filter(m -> m.getSender().equals(sen))
                .forEach(System.out::println);
    }

    public boolean filterByDate (String date) {
        try {
            LocalDate target = LocalDate.parse(date,DATE_DTF);
            this.messages.stream()
                    .filter(m ->m.getTimestamp().toLocalDate().equals(target))
                    .forEach(System.out::println);
            return true;
        } catch (Exception e) {
            System.out.println("Nhập ngày không hợp lệ (dd-MM-yyyy)");
            return false;
        }

    }

}
