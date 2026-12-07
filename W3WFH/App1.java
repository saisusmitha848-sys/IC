class ATM {
    private int accNo;
    private int pin;
    private double balance;

    ATM(int accNo, int pin, double balance) {
        this.accNo = accNo;
        this.pin = pin;
        this.balance = balance;
    }

    boolean verifyPin(int p) {
        return pin == p;
    }

    void withdraw(int p, double amount) {
        if (verifyPin(p)) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                System.out.println("Withdrawal Successful");
            } else {
                System.out.println("Invalid Amount or Insufficient Balance");
            }
        } else {
            System.out.println("Wrong PIN");
        }
    }

    void balanceEnquiry(int p) {
        if (verifyPin(p))
            System.out.println("Balance: " + balance);
        else
            System.out.println("Wrong PIN");
    }
}

class App1 {
    public static void main(String[] args) {
        ATM a = new ATM(101, 1234, 10000);

        a.withdraw(1234, 2000);
        a.balanceEnquiry(1234);
        a.withdraw(1111, 500);
    }
}