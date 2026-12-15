package Session10.exericse3;

import java.util.LinkedList;

public class ManagerUser {
    private LinkedList<User> linkedList;

    public ManagerUser() {
        linkedList = new LinkedList<>();
    }

    public void addUser (User user) {
        if (user == null) {
            System.out.println("Add is failed! User is null ");
            return;
        }
        linkedList.add(user);
        System.out.println("Add user is successful");
    }

    public void deleteUser (String email) {
        boolean isDeleted = this.linkedList.removeIf(user -> user.getEmail().equals(email));
        if (isDeleted) {
            System.out.println("Delete user is successful");
        } else {
            System.out.println("Not founded user ");
        }
    }

    public void displayUsers() {
        if (this.linkedList.isEmpty()) {
            System.out.println("List have not user yet ");
            return;
        }
        for (User user : this.linkedList) {
            System.out.println(user);
        }
    }

}
