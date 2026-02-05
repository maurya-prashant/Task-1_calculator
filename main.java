import java.util.*;

public class main {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    calculator calc = new calculator();

    boolean running = true;

    while(running){

        System.out.println("\n=====CALCULATOR MENU=====");
        System.out.println("1. Addition");
        System.out.println("2.Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Exit");

        int choice = sc.nextInt();

        if(choice==5){
            System.out.println("Thank you for using Calculator");
            break;
        }

        System.out.println("Enter the first number: ");
        double num1 = sc.nextDouble();

        System.out.println("Enter the second number: ");
        double num2 = sc.nextDouble();

        try {
            double result;

            switch(choice){
                case 1: 
                result = calc.add(num1, num2);
                break;

                case 2: 
                result = calc.subtract(num1, num2);
                break;
                case 3: 
                result = calc.multiply(num1, num2);
                break;

                case 4: 
                result = calc.divide(num1, num2);
                break;

                default:
                    System.out.println("Invalid choice!");
                    continue;
            }
               System.out.println("Result: " + result);
               
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    sc.close();
}
}
