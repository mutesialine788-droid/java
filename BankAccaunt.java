
class BankAccount {

    String accountHolder;
    double balance;

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }

    void displayBalance() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

public class BankAccaunt {
    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        account.accountHolder = "Grace";
        account.balance = 50000;

        account.deposit(10000);

        account.displayBalance();
    }
}
