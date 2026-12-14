package Session10.exericse2;

import java.util.HashMap;

public class ManagerBook {
    private HashMap<String,Book> hashMapBook;

    public ManagerBook() {
        hashMapBook = new HashMap<>();
    }

    public void addBook(Book book){
        hashMapBook.put(book.getBookName(),book);
    }

    public void searchBook (String bookName) {
        boolean isExist = false;
        for (String key : this.hashMapBook.keySet()) {
            if (key.contains(bookName)) {
                System.out.println("The book to search: ");
                System.out.println(hashMapBook.get(key));
                isExist = true;
            }
        }
        if (!isExist) {
            System.out.println("Not found book !");
        }
    }

    public void displayBooks() {
        if (this.hashMapBook.isEmpty()){
            System.out.println("Have no book in list");
            return;
        }
        for (Book book : hashMapBook.values()) {
            System.out.println(book);
        }
    }

}
