package sofa1;

public class Main {
    public static void main(String[] args) {
        TriangularSequence ts = new TriangularSequence();
        int n = 10; // Пример: количество элементов для генерации

        int[] sequence = ts.generate(n);

        // Вывод последовательности
        for (int num : sequence) {
            System.out.print(num + " ");
        }
    }
}
