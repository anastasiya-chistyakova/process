import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Ввод значения x
        System.out.print("Введите верхний предел: ");
        double x = scanner.nextDouble();
        // Определяем количество членов ряда для вычисления
        double sum = 0.0;
        // Вычисляем сумму ряда
        for (int n = 0; n < x; n++) {
            double temp = (1.0 / (2 * n + 1)) * Math.pow(x, 2 * n + 1);
            sum += temp;
        }
        // Умножаем сумму на 2
        double result = 2 * sum;
        // Выводим результат
        System.out.println("Результат: " + result);
        scanner.close();
    }
}