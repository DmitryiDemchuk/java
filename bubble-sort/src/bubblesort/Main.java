package bubblesort;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Введите целые числа через пробел и нажмите Enter:");
            if (!scanner.hasNextLine()) {
                return;
            }

            String[] parts = scanner.nextLine().strip().split("\\s+");
            int[] numbers = new int[parts.length];
            for (int i = 0; i < parts.length; i++) {
                numbers[i] = Integer.parseInt(parts[i]);
            }

            bubbleSort(numbers);
            System.out.println("Отсортированный массив: " + Arrays.toString(numbers));
        } catch (NumberFormatException exception) {
            System.out.println("Введите хотя бы одно целое число в диапазоне от -2147483648 до 2147483647.");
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
