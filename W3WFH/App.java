class BankAccount {
    int accNo;
    String name;
    double balance;

    BankAccount(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance or Invalid Amount");
        }
    }

    void displayBalance() {
        System.out.println(name + " Balance: " + balance);
    }
}

class App {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount(101, "Sai", 5000);
        BankAccount b2 = new BankAccount(102, "Ravi", 3000);

        b1.deposit(1000);
        b1.withdraw(2000);
        b1.displayBalance();

        b2.displayBalance();
    }
}