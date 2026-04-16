import static java.lang.System.out;
import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        out.println("Press + for add, - for sub, * for mul and / for div");

        String user;
        do {
            out.println("Select the operator");
            String operator = sc.next();

            switch (operator) {
                case "+": {
                    out.println("Enter first number");
                    int x = sc.nextInt();
                    out.println("Enter second number");
                    int y = sc.nextInt();
                    int z = x + y;
                    out.println(x + "+" + y + "=" + z);
                    break;
                }
                case "-": {
                    out.println("Enter first number");
                    int nr1 = sc.nextInt();
                    out.println("Enter second number");
                    int nr2 = sc.nextInt();
                    int sub1 = nr1 - nr2;
                    out.println(nr1 + "-" + nr2 + "=" + sub1);
                    break;
                }
                case "*": {
                    out.println("Enter first number");
                    int num1 = sc.nextInt();
                    out.println("Enter second number");
                    int num2 = sc.nextInt();
                    int mul3 = num1 * num2;
                    out.println(num1 + "*" + num2 + "=" + mul3);
                    break;
                }
                case "/": {
                    out.println("Enter first number");
                    int div1 = sc.nextInt();
                    out.println("Enter second number");
                    int div2 = sc.nextInt();
                    while (div2 == 0) {
                        out.println("Error division by 0. Please re-enter the second number");
                        div2 = sc.nextInt();
                    }
                    int div = div1 / div2;
                    out.println(div1 + "/" + div2 + "=" + div);
                    break;
                }
                default:
                    out.println("Invalid operator. Use one of +, -, *, /");
            }

            out.println("Press '+', '-', '*', or '/' to continue");
            user = sc.next();
        } while (user.equals("+") || user.equals("-") || user.equals("*") || user.equals("/"));

        sc.close();
    }
}
