package bubblesort;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Целые числа через пробел:");
            if (!scanner.hasNextLine()) {
                return;
            }

            String[] parts = scanner.nextLine().strip().split("\\s+");
            int[] numbers = new int[parts.length];
            for (int i = 0; i < parts.length; i++) {
                numbers[i] = Integer.parseInt(parts[i]);
            }

            bubbleSort(numbers);
            System.out.println(Arrays.toString(numbers));
        } catch (NumberFormatException exception) {
            System.out.println("Неверный ввод.");
        }
    }

    private static void bubbleSort(int[] numbers) {
        // За каждый проход наибольший элемент оставшейся части перемещается вправо.
        for (int end = numbers.length - 1; end > 0; end--) {
            for (int i = 0; i < end; i++) {
                if (numbers[i] > numbers[i + 1]) {
                    int left = numbers[i];
                    numbers[i] = numbers[i + 1];
                    numbers[i + 1] = left;
                }
            }
        }
    }
}
