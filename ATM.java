import java.util.Scanner;

class SimpleATM {
    private float balance;

    // Constructor initializes account balance
    SimpleATM(float balance) {
        this.balance = balance;
    }

    void showBalance() {
        System.out.println("Balance: " + balance);
    }

    void deposit(float money) {
        balance = balance + money;
    }

    void withdraw(float amount) {
        balance = balance - amount;
    }
}

public class ATM {
    public static void main(String[] args) {
        SimpleATM atm = new SimpleATM(5000);  // Starting balance
        int operation = 0;
        float Amount;

        Scanner ob = new Scanner(System.in);

        do {
            System.out.println("Press 1. Check Balance\n2. Deposit Money\n3. Withdraw Money\n4. Exit");
            operation = ob.nextInt();

            switch (operation) {
                case 1:
                    atm.showBalance();
                    break;
                case 2:
                    System.out.println("Enter the amount of money to be deposited: ");
                    Amount = ob.nextFloat();
                    atm.deposit(Amount);
                    atm.showBalance();  // Show updated balance
                    break;
                case 3:
                    System.out.println("Enter the amount of money to be withdrawn: ");
                    Amount = ob.nextFloat();
                    atm.withdraw(Amount);  // Fixed: was missing
                    atm.showBalance();     // Show updated balance
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Invalid operation chosen.");
            }
        } while (operation != 4);
    }
}
