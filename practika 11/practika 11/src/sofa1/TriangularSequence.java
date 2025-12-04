package sofa1;

public class TriangularSequence {
    // Метод для генерации треугольной последовательности
    public int[] generate(int n) {
        int[] sequence = new int[n];
        int index = 0;

        for (int i = 1; index < n; i++) {
            for (int j = 0; j < i && index < n; j++) {
                sequence[index++] = i;
            }
        }

        return sequence;
    }
}