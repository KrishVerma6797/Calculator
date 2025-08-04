import java.util.*;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a, b;

        System.out.print("Enter first number: ");
        a = sc.nextDouble();

        while (true) {
            System.out.print("Enter operation (+, -, *, /) or '=' to finish: ");
            String input = sc.next();

            if (input.equals("=")) {
                break;
            }

            char operator = input.charAt(0);

            System.out.print("Enter another number: ");
            b = sc.nextDouble();

            switch (operator) {
                case '+':
                    a = a + b;
                    break;
                case '-':
                    a = a - b;
                    break;
                case '*':
                    a = a * b;
                    break;
                case '/':
                    if (b == 0) {
                        System.out.println(" Error: Cannot divide by zero.");
                        continue;
                    }
                    a = a / b;
                    break;
                default:
                    System.out.println(" Invalid operator. Please enter +, -, *, / or =");
                    continue;
            }

            System.out.printf(" Current result: %.2f\n\n", a);
        }

        System.out.printf(" Final result: %.2f\n", a);
        sc.close();
    }
}
