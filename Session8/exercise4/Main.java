package Session8.exercise4;

public class Main {
    public static void main(String[] args) {
        // Initalize account A and B
        BankAccount accountA = new BankAccount("A001","Nguyen Van A","035123321");
        BankAccount accountB = new BankAccount("B001","Nguyen Van B","035456654");

        // deposit account A
        accountA.deposit(1000);

        // transfer money from account A to account B
        double transferAmount = 300;
        accountA.withdraw(transferAmount);
        accountB.deposit(transferAmount);

        // display the balance of the accounts
        accountA.displayBalance();
        accountB.displayBalance();



    }
}
