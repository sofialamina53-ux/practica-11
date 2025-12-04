package sofa2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите натуральное число n: ");
        int n = scanner.nextInt(); // Считываем значение n

        NumberPrinter numberPrinter = new NumberPrinter();
        numberPrinter.printNumbers(n); // Выводим числа от 1 до n

        scanner.close();
    }
}