package Session9.exercise2.ra.entity;

import java.util.Scanner;

public abstract class Pet {
    private String petId;
    private String petName;
    private int petAge;


    public Pet () {};
    public Pet (String petId,String petName, int petAge) {
        setPetId(petId);
        setPetAge(petAge);
        setPetName(petName);
    }

    public String getPetId() {
        return petId;
    }

    public void setPetId(String petId) {
        String regex = "[CD]\\d{3}";
        if (petId.matches(regex)) {
            this.petId = petId;
        } else {
            System.err.println("The pet ID must consist of 4 characters, staring with C or D, followed by 3 digits");
        }
    }

    public String getPetName() {
        return petName;
    }

    public void setPetName(String petName) {
        if (petName.length()<20 || petName.length() >50) {
            System.err.println("Pet name is too long or too short");
            return;
        }
        this.petName = petName;
    }

    public int getPetAge() {
        return petAge;
    }

    public void setPetAge(int petAge) {
        if (petAge<=0) {
            System.err.println("Pet age is not correct");
            return;
        }
        this.petAge = petAge;
    }

    // inputData
    public void inputData (Scanner scanner) {
        System.out.print("Enter the pet ID: ");
        setPetId(scanner.nextLine());
        System.out.print("Enter the pet name: ");
        setPetName(scanner.nextLine());
        System.out.print("Enter the pet age: ");
        setPetAge(Integer.parseInt(scanner.nextLine()));
    }

    // display pet information
    public void displayData() {
        System.out.printf("Pet ID: %s, Name: %s, Age: %d%n",getPetId(),getPetName(),getPetAge());
    }

    // abstract method peak
    public abstract void speak();

}
