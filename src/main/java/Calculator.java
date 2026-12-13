import java.util.Scanner;

public class Calculator {
    private static final String EXIT_COMMAND = "s";
    private static final String RESET_COMMAND = "c";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double res = scanner.nextDouble();

        while (true) {
            String command = scanner.next();
            if (command.equalsIgnoreCase(EXIT_COMMAND)) {
                break;
            }
            if (command.equalsIgnoreCase(RESET_COMMAND)) {
                res = scanner.nextDouble();
                continue;
            }

            char operation = command.charAt(0);
            double secondNumber = scanner.nextDouble();
            switch (operation) {
                case '+':
                    res += secondNumber;
                    break;
                case '-':
                    res -= secondNumber;
                    break;
                case '*':
                    res *= secondNumber;
                    break;
                case '/':
                    if (secondNumber == 0.0) {
                        System.out.println("Ошибка: попытка деления на ноль");
                        continue;
                    }
                    res /= secondNumber;
                    break;
                default:
                    System.out.println("Ошибка: неизвестная операция");
                    continue;
            }
            System.out.println(res);
        }

        scanner.close();
    }
}
