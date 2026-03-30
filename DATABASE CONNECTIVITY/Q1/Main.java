public class Main {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("ACC1001", "Alice Johnson", 1500.00);
        BankAccount account2 = new BankAccount("ACC2002", "Bob Smith", 2500.00);

        // Transactions for account1
        account1.deposit(500.00);
        account1.deposit(200.00);
        account1.withdraw(300.00);

        // Transactions for account2
        account2.deposit(1000.00);
        account2.deposit(150.00);
        account2.withdraw(700.00);

        System.out.println("\nFinal Account Information:");
        System.out.println("--------------------------");
        account1.displayAccountInfo();
        System.out.println("Current Balance: " + account1.checkBalance());
        System.out.println();
        account2.displayAccountInfo();
        System.out.println("Current Balance: " + account2.checkBalance());
    }
}
