package sofa3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите число A: ");
        int A = scanner.nextInt(); // Считываем значение A

        System.out.print("Введите число B: ");
        int B = scanner.nextInt(); // Считываем значение B

        NumberRangePrinter rangePrinter = new NumberRangePrinter();
        rangePrinter.printRange(A, B); // Выводим числа от A до B

        scanner.close();
    }
}
