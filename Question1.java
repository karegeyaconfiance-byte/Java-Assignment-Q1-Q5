
public class Question1 {

    // Q1(a):
    // Class is a blueprint for creating objects.
    // Object is an instance of a class.

    static class BankAccount {
        String accountNumber;
        String ownerName;
        double balance;

        BankAccount(String accountNumber, String ownerName, double balance) {
            this.accountNumber = accountNumber;
            this.ownerName = ownerName;
            this.balance = balance;
        }

        void deposit(double amount) {
            balance = balance + amount;
        }

        void withdraw(double amount) {
            if (balance >= amount) {
                balance = balance - amount;
            } else {
                System.out.println("Insufficient funds");
            }
        }

        void printDetails() {
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Owner Name: " + ownerName);
            System.out.println("Balance: " + balance);
        }
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("12345", "Alex", 50000);

        account.deposit(10000);
        account.withdraw(5000);
        account.printDetails();
    }
}
