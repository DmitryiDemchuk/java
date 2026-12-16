package interest;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("1 — найти итоговое число, 2 — найти процент за период.");
            int mode = Integer.parseInt(scanner.next());
            if (mode != 1 && mode != 2) {
                throw new IllegalArgumentException("Выберите режим 1 или 2.");
            }

            System.out.println("Введите начальное число:");
            double initial = Double.parseDouble(scanner.next());
            System.out.println(mode == 1 ? "Введите процент за период:" : "Введите конечное число:");
            double value = Double.parseDouble(scanner.next());
            System.out.println("Введите целое число периодов:");
            int periods = Integer.parseInt(scanner.next());

            double result = mode == 1 ? finalAmount(initial, value, periods) : requiredRate(initial, value, periods);
            if (!Double.isFinite(result)) {
                throw new IllegalArgumentException("Результат слишком велик для вычисления.");
            }
            String format = mode == 1 ? "Итоговое число: %.6f%n" : "Процент за период: %.6f%%%n";
            System.out.printf(format, result);
        } catch (NoSuchElementException | NumberFormatException exception) {
            System.out.println("Введите число в каждом поле. Для дробной части используйте точку.");
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private static double finalAmount(double initial, double percent, int periods) {
        if (!Double.isFinite(initial) || initial < 0 || !Double.isFinite(percent) || percent < -100 || periods < 0) {
            throw new IllegalArgumentException("Начальное число и периоды должны быть неотрицательными, процент — не ниже -100.");
        }
        if (initial == 0 || periods == 0 || percent == 0) {
            return initial;
        }
        // Формула initial × (1 + percent / 100)^periods в логарифмах.
        return Math.exp(Math.log(initial) + periods * Math.log1p(percent / 100));
    }

    private static double requiredRate(double initial, double target, int periods) {
        if (!Double.isFinite(initial) || initial <= 0 || !Double.isFinite(target) || target < 0 || periods <= 0) {
            throw new IllegalArgumentException("Начальное число и периоды должны быть больше нуля, конечное число — неотрицательным.");
        }
        // Формула ((target / initial)^(1 / periods) - 1) × 100 в логарифмах.
        return Math.expm1((Math.log(target) - Math.log(initial)) / periods) * 100;
    }
}
