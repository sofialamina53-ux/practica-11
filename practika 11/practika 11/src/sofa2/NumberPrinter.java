package sofa2;

public class NumberPrinter {
    // Метод для вывода чисел от 1 до n
    public void printNumbers(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }
        System.out.println(); // Перевод строки после вывода
    }
}
