class BankAccount {

    private double balance;

    public void deposit(double amount) {

        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount deposited");
        } else {
            System.out.println("Invalid amount");
        }
    }

    public void withdraw(double amount) {

        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount withdrawn");
        } else {
            System.out.println("Insufficient balance or invalid amount");
        }
    }

    public double getBalance() {
        return balance;
    }
}

class Main {

    public static void main(String[] args) {

        BankAccount b = new BankAccount();

        b.deposit(5000);
        b.withdraw(1000);

        System.out.println("Balance = " + b.getBalance());
    }
}