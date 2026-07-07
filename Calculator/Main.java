package Calculator;

import java.util.Scanner;

public class Main {
   
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Number: ");
        int a = sc.nextInt();

        System.out.print("Enter Second Number: ");
        int b = sc.nextInt();

        System.out.println("\n===== Calculator =====");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        AddSubtract as = new AddSubtract();
        MultiplyDivide md = new MultiplyDivide();

        switch(choice)
        {
            case 1:
                System.out.println("Result = " + as.add(a,b));
                break;

            case 2:
                System.out.println("Result = " + as.subtract(a,b));
                break;

            case 3:
                System.out.println("Result = " + md.multiply(a,b));
                break;

            case 4:
                if(b==0)
                    System.out.println("Division by zero is not possible.");
                else
                    System.out.println("Result = " + md.divide(a,b));
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
    
}
