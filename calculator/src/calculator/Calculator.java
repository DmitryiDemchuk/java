package calculator;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Scanner;

public class Calculator {
    private static BigDecimal calculate(String expression) {
        String[] parts = expression.strip().split("\\s+");
        if (parts.length != 3 || expression.contains("e") || expression.contains("E")) {
            throw new IllegalArgumentException("Неверный формат выражения.");
        }

        BigDecimal left = new BigDecimal(parts[0]);
        BigDecimal right = new BigDecimal(parts[2]);
        return switch (parts[1]) {
            case "+" -> left.add(right);
            case "-" -> left.subtract(right);
            case "*" -> left.multiply(right);
            case "/" -> left.divide(right, MathContext.DECIMAL128);
            default -> throw new IllegalArgumentException("Неизвестный знак операции.");
        };
    }

    static void run() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Вводите по одному выражению на строку, например 2 * 6.5. Для выхода введите любой текст.");
            while (scanner.hasNextLine()) {
                BigDecimal result = calculate(scanner.nextLine());
                System.out.println(result.stripTrailingZeros().toPlainString());
            }
        } catch (IllegalArgumentException exception) {
            System.out.println("Неверное выражение. Калькулятор завершил работу.");
        } catch (ArithmeticException exception) {
            System.out.println("Делить на ноль нельзя. Калькулятор завершил работу.");
        }
    }
}
