package Session9.exercise2.ra.presentation;

import Session9.exercise2.ra.entity.Cat;
import Session9.exercise2.ra.entity.Dog;
import Session9.exercise2.ra.entity.Pet;

import java.util.Scanner;

public class PetManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isStop = false;
        int select = 0;

        // dung arr chua cac pet de quan ly , khong dung Arraylist
        Pet[] arrPet = new Pet[100];
        int currentIndex = 0 ;

        // Dùng biến isStop để dừng vòng do while chương trình
        do {
            displayMenu();

            // try catch neu nguoi dung nhap tao lao
            while (true){  // nếu nhập đúng định dạng select thì sẽ break vòng while này
                try {
                    select = Integer.parseInt(sc.nextLine());
                    if (select>0 && select<7){
                        break;
                    }
                    System.err.println("Select is between 1 and 6");
                } catch (Exception e) {
                    System.err.println("Let enter integer number !");
                }
            }


            // switch case

            switch (select) {
                case 1:
                    System.out.println("1. Show all pet");

                    if (currentIndex == 0) {
                        System.out.println("Have no data pet !");
                        break;
                    }
                    for (int i = 0; i < currentIndex; i++) {
                        arrPet[i].displayData();
                    }

                    System.out.println("--------END-------");
                    break;

                case 2:
                    System.out.println("2. Add pet");
                    System.out.println("Add cat or dog");
                    String inputType = sc.nextLine();
                    if (inputType.equalsIgnoreCase("cat")) {
                        arrPet[currentIndex] = new Cat();
                        arrPet[currentIndex++].inputData(sc);
                        System.out.println(currentIndex);
                    } else if (inputType.equalsIgnoreCase("dog")) {
                        arrPet[currentIndex] = new Dog();
                        arrPet[currentIndex++].inputData(sc);
                        System.out.println(currentIndex);

                    } else {
                        System.err.println("Add pet is not successful");
                    }
                    break;

                case 3:
                    System.out.println("3. Speak pet voice");
                    for (int i = 0; i < currentIndex; i++) {
                        arrPet[i].speak();
                    }
                    break;

                case 4:
                    System.out.println("4. Delete pet by pet ID ");
                    System.out.print("Enter pet ID: ");

                    String deleteID = sc.nextLine();
                    boolean deleteSuccess = false;

                    for (int i = 0; i < currentIndex; i++) {
                        if (arrPet[i].getPetId().equalsIgnoreCase(deleteID)) {
                            for (int j = i; j < currentIndex; j++) {
                                arrPet[j] = arrPet[j+1];
                            }
                            // gan lai vi tri current sau khi xoa phan tu, currentIndex cung giam di 1
                            arrPet[currentIndex--] = null;
                            deleteSuccess = true;
                            break;
                        }
                    }
                    if (deleteSuccess) {
                        System.out.println("Delete pet ID ("+deleteID+") is successful");
                    } else {
                        System.out.println("Not found pet ID: "+deleteID);
                    }

                    break;

                case 5:
                    System.out.println("5. Search pet by pet name");
                    System.out.print("Enter pet name: ");
                    String searchName = sc.nextLine();
                    boolean searchSuccess = false;

                    for (int i = 0; i < currentIndex; i++) {
                        if (arrPet[i].getPetName().equalsIgnoreCase(searchName)) {
                            arrPet[i].displayData();
                            searchSuccess = true;
                            break;
                        }
                    }
                    if (!searchSuccess) {
                        System.out.println("Not found pet name");
                    }
                    break;

                case 6:
                    System.out.println("OUT Application");
                    isStop = true;
                    break;
                default:
                    System.err.println("Selection is not correct !");
            }
        } while (!isStop);
    }

    static void displayMenu() {
        System.out.println("*** PET MANAGEMENT ***");
        System.out.println("1. Display the list of the pet");
        System.out.println("2. Add pet");
        System.out.println("3. Speak voice of pet");
        System.out.println("4. Delete pet by pet ID");
        System.out.println("5. Search Pet by pet name");
        System.out.println("6. Out");
        System.out.print("Enter your selection: ");
    }


}
