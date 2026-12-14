package Session10.exericse2;



import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ManagerBook manager = new ManagerBook();
        int choice;

        while (true) {
            System.out.println("********* MANAGER BOOK APP ********");
            System.out.println("1. Add new book");
            System.out.println("2. Search book by name");
            System.out.println("3. Display the list of book");
            System.out.println("4. Out! ");

            choice = InputData.intInput(sc,"Input your choice");
            try {
                switch (choice) {
                    case 1 :
                        System.out.println("---- ADD NEW BOOK ----");
                        String bookName = InputData.stringInput(sc, "Input book name");
                        String author = InputData.stringInput(sc, "Input book author");
                        int realerYear = InputData.intInput(sc, "Input realer year");
                        Book newBook = new Book(bookName,author,realerYear);
                        manager.addBook(newBook);
                        System.out.println("ADD NEW BOOK IS SUCCESSFUL");
                        break;
                    case 2 :
                        System.out.println("---- SEARCH BOOK BY NAME ----");
                        String search = InputData.stringInput(sc, "Input book name to search");
                        manager.searchBook(search);
                        break;
                    case 3 :
                        System.out.println("---- DISPLAY THE LIST BOOK ----");
                        manager.displayBooks();
                        break;
                    case 4 :
                        System.out.println("---- OUT ---0");
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Choice is not correct");
                }

            } catch (Exception e){
                System.out.println("Choice is not correct");
            }
        }
    }
}
