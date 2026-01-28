public class BankAccount {
    public static String bankName = "Axis Bank";
    private double balance;
    public BankAccount(double balance) {
        this.balance = balance;
    }
    public void deposit(double amount) {
        this.balance += amount;
        System.out.println("Available Balance: " + this.balance);
    }

    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount(100);
        BankAccount acc2 = new BankAccount(300);
        acc1.deposit(50);
        System.out.println("acc1 Balance: " + acc1.balance + " acc2 Balance: " + acc2.balance);
    }
}
