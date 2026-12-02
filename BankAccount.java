
public class BankAccount {

    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void deposit(double amount) {
        //add the amount to the balance
    }

    public boolean withdraw(double amount) {
        double totalWithdrawal = amount + 2;

        if (amount > 0 && balance - totalWithdrawal >= 50) {
            balance -= totalWithdrawal;
            return true;
        }

        return false;
    }

    public String getAccountSummary() {
        return accountHolder + ": $" + balance;
    }
}
