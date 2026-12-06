package Session7.exercise2;

public class Main {
    public static void main(String[] args) {
        Book myBook = new Book();

        // set attribute
        myBook.setTitle("Java Programming");
        myBook.setAuthor("John Doe");

        // set a valid price
        myBook.setPrice(29.99);

        // display book information
        System.out.println("Title: " + myBook.getTitle());
        System.out.println("Author: " + myBook.getAuthor());
        System.out.println("Price: " + myBook.getPrice());

        // try to change price successfully
        myBook.setPrice(35.50);
        System.out.println("New price: " + myBook.getPrice());

        // try to change not valid price
        myBook.setPrice(-5.00);

    }
}
