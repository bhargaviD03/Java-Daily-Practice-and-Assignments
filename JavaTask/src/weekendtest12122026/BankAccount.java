package weekendtest12122026;

public class BankAccount {

    private long accountnumber;
    private String holdername;
    private double balance;
    
    public BankAccount(long accountnumber, String holdername, double balance) {
        this.accountnumber = accountnumber;
        this.holdername = holdername;
        this.balance = balance;
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount Deposited: " + amount);
        } else {
            System.out.println("Invalid Deposit");
        }
    }
    public void display() {
        System.out.println("Account Number: " + accountnumber);
        System.out.println("Holder Name: " + holdername);
        System.out.println("Balance: " + balance);
    }
    public static void main(String[] args) {
        BankAccount b = new BankAccount(986754364, "Bhargavi", 9000);

        b.deposit(2000);

        b.display();
    }
}
