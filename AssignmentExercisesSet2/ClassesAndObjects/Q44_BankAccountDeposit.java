class BankAccountQ44 {
    public String accountHolder;
    public double balance;

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void displayBalance() {
        System.out.println(accountHolder + "'s balance = " + balance);
    }
}

public class Q44_BankAccountDeposit {
    public static void main(String[] args) {
        BankAccountQ44 account = new BankAccountQ44();
        account.accountHolder = "Mustafa";
        account.balance = 500.0;

        account.deposit(150.0);
        account.displayBalance();
    }
}
