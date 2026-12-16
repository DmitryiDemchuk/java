/*
 * Инкапсуляция позволяет скрыть состояние объекта и управлять его изменением
 * через методы. В этом примере счёт табло хранится в закрытом поле score.
 * Его можно прочитать через getScore(), а начислить очки — через addBasket().
 * Метод принимает только 1, 2 или 3 очка. После трёх попаданий счёт равен 6,
 * а попытка начислить 4 очка отклоняется и оставляет счёт прежним.
 *
 * Избыточная инкапсуляция усложняет код, когда ограничения не защищают
 * полезных правил.
 */
package oop;

public class BasketballScoreboard {
    private int score;

    public int getScore() {
        return score;
    }

    public void addBasket(int points) {
        if (points < 1 || points > 3) {
            throw new IllegalArgumentException("За попадание можно начислить только 1, 2 или 3 очка.");
        }
        score += points;
    }

    static void runExample() {
        BasketballScoreboard scoreboard = new BasketballScoreboard();
        scoreboard.addBasket(1);
        scoreboard.addBasket(2);
        scoreboard.addBasket(3);
        System.out.println("Счёт после трёх попаданий: " + scoreboard.getScore());

        try {
            scoreboard.addBasket(4);
        } catch (IllegalArgumentException exception) {
            System.out.println("Начисление отклонено: " + exception.getMessage());
        }
        System.out.println("Итоговый счёт: " + scoreboard.getScore());
    }
}
