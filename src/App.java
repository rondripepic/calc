import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        float number1 = 0;
        float number2 = 0;
        float result = 0;
        String operator = "";
        System.out.print("Enter the first number: ");
        number1 = scanner.nextFloat();
        System.out.print("Enter the second number: ");
        number2 = scanner.nextFloat();
        System.out.print("Enter the operator (+, -, *, /): ");
        operator = scanner.next();
        System.out.println("calculating...");
        if (operator.equals("+")) {
            result = number1 + number2;
        } else if (operator.equals("-")) {
            result = number1 - number2;
        } else if (operator.equals("*")) {
            result = number1 * number2;
        } else if (operator.equals("/")) {
            result = number1 / number2;
        } else {
            System.out.println("Invalid operator");
        }
        System.out.println("Result: " + result);
    }
}
