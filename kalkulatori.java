import static java.lang.System.out;
import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        out.println("Shtypni + per mbledhje, - per zbritje, * per shumzim dhe / per pjestim");

        String user;
        do {
            out.println("Zgjidh veprimin");
            String operator = sc.next();

            switch (operator) {
                case "+": {
                    out.println("Vendosni numrin e pare");
                    int x = sc.nextInt();
                    out.println("Vendosni numrin e dyte");
                    int y = sc.nextInt();
                    int z = x + y;
                    out.println(x + "+" + y + "=" + z);
                    break;
                }
                case "-": {
                    out.println("Vendosni numrin e pare");
                    int nr1 = sc.nextInt();
                    out.println("Vendosni numrin e dyte");
                    int nr2 = sc.nextInt();
                    int sub1 = nr1 - nr2;
                    out.println(nr1 + "-" + nr2 + "=" + sub1);
                    break;
                }
                case "*": {
                    out.println("Vendosni numrin e pare");
                    int num1 = sc.nextInt();
                    out.println("Vendosni numrin e dyte");
                    int num2 = sc.nextInt();
                    int mul3 = num1 * num2;
                    out.println(num1 + "*" + num2 + "=" + mul3);
                    break;
                }
                case "/": {
                    out.println("Vendosni numrin e pare");
                    int div1 = sc.nextInt();
                    out.println("Vendosni numrin e dyte");
                    int div2 = sc.nextInt();
                    while (div2 == 0) {
                        out.println("Gabim! Pjestim me 0, vendosni serish numrin e dyte");
                        div2 = sc.nextInt();
                    }
                    int div = div1 / div2;
                    out.println(div1 + "/" + div2 + "=" + div);
                    break;
                }
                default:
                    out.println("Veprom i gabuar. Perdor simbolet +, -, *, /");
            }

            out.println("Shtypni '+', '-', '*', ose '/' per te vazhduar");
            user = sc.next();
        } while (user.equals("+") || user.equals("-") || user.equals("*") || user.equals("/"));

        sc.close();
    }
}
