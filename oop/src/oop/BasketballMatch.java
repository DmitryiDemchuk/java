package oop;

import java.util.List;

/*
 * Композиция: матч сам создаёт четыре четверти. Каждая четверть
 * является частью конкретного матча и не используется в других матчах.
 *
 * Агрегация: команды создаются отдельно и передаются в матч.
 * Они существуют независимо от него, поэтому те же объекты команд
 * можно передать в следующий матч. У следующего матча будут свои четверти.
 */
public class BasketballMatch {

    //рекорд так как хранят одно неизменяемое значение. Так мы сокращаем объем кода.
    private record Team(String name) {}

    private record Quarter(int number) {}

    private static class Match {
        private final Team home;
        private final Team away;
        private final List<Quarter> quarters = List.of(
                new Quarter(1), new Quarter(2), new Quarter(3), new Quarter(4));

        Match(Team home, Team away) {
            this.home = home;
            this.away = away;
        }

        void printInfo(String title) {
            System.out.printf("%s: %s — %s. Четвертей: %d.%n",
                    title, home.name(), away.name(), quarters.size());
        }
    }

    static void runExample() {
        Team lakers = new Team("Лос-Анджелес Лейкерс");
        Team spurs = new Team("Сан-Антонио Спёрс");
        Match firstMatch = new Match(lakers, spurs);
        Match secondMatch = new Match(lakers, spurs);

        firstMatch.printInfo("Первый матч");
        secondMatch.printInfo("Второй матч");

        boolean sameTeams = firstMatch.home == secondMatch.home && firstMatch.away == secondMatch.away;
        boolean differentFirstQuarters = firstMatch.quarters.get(0) != secondMatch.quarters.get(0);
        System.out.println("В обоих матчах одни и те же объекты команд: " + (sameTeams ? "да" : "нет"));
        System.out.println("Первые четверти — разные объекты: " + (differentFirstQuarters ? "да" : "нет"));
    }
}
