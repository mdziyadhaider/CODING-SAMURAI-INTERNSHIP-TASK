import java.util.Scanner;
/*Two ways of solving this problem:
  1. The one performed below
  2. Instead of taking character input of the operator, we take integer input by giving the user 5 choices in numbered form*/
class Calculator
{
    public static void main(String[] args)
    {
        Scanner ob =new Scanner(System.in);
        int num1, num2;
        char operator;
        //Taking user input of both numbers
        System.out.println("Enter number 1:");
        num1=ob.nextInt();
        System.out.println("Enter number 2:");
        num2=ob.nextInt();

        //Taking user input for the operation to be performed
        System.out.println("\nEnter the operation to be performed:");
        operator=ob.next().charAt(0);

        int result=0;//variable to store the calculated result
        //using switch case to allow fast working on the operation chosen
        switch (operator)
        {
            case '+': result=num1+num2;
                      break;
            case '-': result=num1-num2;
                break;
            case '*': result=num1*num2;
                break;
            case '/': result=num1/num2;
                break;
            case '%': result=num1%num2;
                break;
            default:
                //Shows this if the operation chosen is not from the above 5
                System.out.println("Wrong operation entered!");
        }
        //if condition is applied bcz the result is initialized to 0 and if the default section in switch case runs, then 0 will not be printed
        if(result!=0)
        {
            System.out.println("Result= "+result);
        }
    }
}
