import java.util.Scanner;
/* We have created two classes:
   1. The first class performs all the required methods. It also uses encapsulation and hides the data for more security.
   2. The second class calls the methods in the first class depending on the user input.
  */
class SimpleATM
{
    private float balance; //variable is private for encapsulation

    SimpleATM(float balance) //a simple constructor to set the balance
    {
        this.balance=balance; // this variable is used to separate the private variable balance and the argument balance
    }

    void showBalance() //when called, this method shows the balance to the user
    {
        System.out.println("Balance: "+balance);
    }

    void deposit(float money) //when called, this method deposits the money and updates the user balance
    {
        balance=balance+money;
    }

    void withdraw(float amount) //when called, this method withdraws the money and updates the balance
    {
        if(amount<=0) //to check if the amount to be withdrawn is feasible and not an imaginary amount
        {
            System.out.println("Amount must pe positive.");
        }
        else if(amount>balance) //to check if the user has sufficient balance or not
        {
            System.out.println("Insufficient Balance.");
        }
        else //updates the balance if everything is feasible
        {
            balance=balance-amount;
        }

    }
}

public class ATM
{
    public static void main(String[] args)
    {
        //an object named atm is created and the constructor is called to set the balance
        SimpleATM atm=new SimpleATM(5000);
        int operation=0; //to accept the user input to perform the tasks
        float Amount; //to accept the amount from the user to be deposited or withdrawn

        Scanner ob=new Scanner(System.in);//Scanner object is created for user input

        do
        {
            //the messages below show the possible options to the user
            System.out.println("Press 1. Check Balance");
            System.out.println("Press 2. Deposit Money");
            System.out.println("Press 3. Withdraw Money");
            System.out.println("Press 4. Exit");

            operation=ob.nextInt();
            //switch-case is used and their respective operations are called through the object atm
            switch (operation)
            {
                case 1:
                    atm.showBalance();
                    break;
                case 2:
                    System.out.println("Enter the amount of money to be deposited: ");
                    Amount=ob.nextFloat();
                    atm.deposit(Amount);
                    break;
                case 3:
                    System.out.println("Enter the amount of money to be withdrawn: ");
                    Amount=ob.nextFloat();
                    atm.withdraw(Amount);
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Invalid operation chosen.");
            }
        }while (operation !=4);
        /*A do-while loop is used so that the user at least sees the menu once.
        Also, there is no increment/decrement in the loop as the runs till the user wants to perform operations
        and only exits when user wants it to end*/
    }

}