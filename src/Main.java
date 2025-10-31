import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Ввод первого числа
        System.out.println("Введите первое число:");
        int a = sc.nextInt();

        System.out.println("Введите второе число:");
        int b = sc.nextInt();

        System.out.println("Введите операцию (+ - * /):");
        String op = sc.next();

        double result;
        switch (op) {
            case "+":
                result = a + b;
                break;
            case "-":
                result = a - b;
                break;
            case "*":
                result = a * b;
                break;
            case "/":
                result = b != 0 ? a/b : Double.NaN;
                break;
            default:
                System.out.println("Неизвестная операция");
                sc.close();
                return;
        }

        System.out.println("Результат: " + result);
        sc.close();
    }
}