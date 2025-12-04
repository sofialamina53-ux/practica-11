package sofa3;

public class NumberRangePrinter {
    // Метод для вывода чисел от A до B включительно
    public void printRange(int A, int B) {
        if (A < B) {
            for (int i = A; i <= B; i++) {
                System.out.print(i + " ");
            }
        } else {
            for (int i = A; i >= B; i--) {
                System.out.print(i + " ");
            }
        }
        System.out.println(); // Перевод строки после вывода
    }
}
