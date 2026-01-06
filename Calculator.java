import java.util.Scanner;

class BasicCalculator {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);
        int num1, num2;
        char operator;

        // Taking user input of both numbers
        System.out.println("Enter number 1:");
        num1 = ob.nextInt();
        System.out.println("Enter number 2:");
        num2 = ob.nextInt();

        // Taking user input for the operation to be performed
        System.out.println("\nEnter the operation to be performed (+ - * / %):");
        operator = ob.next().charAt(0);

        int result = 0; // Must initialize for compiler

        // Using switch case for fast operation selection
        switch (operator) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
                result = num1 * num2;
                break;
            case '/':
                result = num1 / num2;
                break;
            case '%':
                result = num1 % num2;
                break;
            default:
                System.out.println("Wrong operation entered!");
        }

        // Only print if valid operation (not default case)
        if (result != 0) {
            System.out.println("Result = " + result);
        }
    }
}
