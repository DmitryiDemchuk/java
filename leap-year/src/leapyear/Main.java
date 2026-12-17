package leapyear;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Введите год:");
            String input = scanner.hasNextLine() ? scanner.nextLine().strip() : "";
            int year = Integer.parseInt(input);
            if (year <= 0) {
                throw new IllegalArgumentException("Год должен быть больше нуля.");
            }

            System.out.println(isLeapYear(year) ? "Високосный год." : "Не високосный год.");
        } catch (NumberFormatException exception) {
            System.out.println("Введите целый год.");
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private static boolean isLeapYear(int year) {
        return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
    }
}
