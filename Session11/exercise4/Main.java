package Session11.exercise4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ManagerProduct manager = new ManagerProduct();

        int choice;

        while (true) {
            // Menu
            System.out.println("--- Product Management System --- \n" +
                    "1. Add Product\n" +
                    "2. Edit Product\n" +
                    "3. Delete Product\n" +
                    "4. Display Product\n" +
                    "5. Filter Products (Price > 100)\n" +
                    "6. Total Value of Products\n" +
                    "0. Exit");
            choice = InputData.inputInt(sc, "Enter your choice: ");

            switch (choice) {
                case 1 :
                    String id = InputData.inputString(sc, "Enter Product ID: ");
                    String name = InputData.inputString(sc,"Enter Product Name: ");
                    double price = InputData.inputDouble(sc, "Enter Prodct Price: ");
                    Product pro = new Product(id,name,price);
                    manager.addProduct(id,pro);
                    System.out.println("Product added successfully.");
                    break;
                case 2 :
                    String editId = InputData.inputString(sc, "Enter Product ID to edit: ");
                    if (manager.productIsExist(editId)) {
                        String newName = InputData.inputString(sc, "Enter new Product Name: ");
                        double newPrice = InputData.inputDouble(sc, "Enter new Product Price: ");
                        manager.editProduct(editId,newName,newPrice);
                        System.out.println("Edit Product is successful.");
                    } else {
                        System.out.println("Product is not exist !");
                    };
                    break;
                case 3 :
                    String deleteId = InputData.inputString(sc, "Enter Product ID to delete: ");
                    if (manager.deleteProduct(deleteId)){
                        System.out.println("Product deleted successfully.");
                    } else {
                        System.out.println("Product is not exist !");
                    };
                    break;
                case 4 :
                    System.out.println("List of Product:");
                    manager.displayProducts();
                    break;
                case 5 :
                    System.out.println("Products with price greater than 100: ");
                    manager.filterByPrice(100);
                    break;
                case 6 :
                    System.out.println("Total value of products: "+manager.calculateTotalAmount());
                    break;
                case 0 :
                    System.out.println("Exit !");
                    System.exit(0);
                default:
                    System.out.println("Your choice is incorrect");
            }

        }
    }
}
