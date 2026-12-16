import zoo.Zoo;

public class Main {
    public static void main(String[] args) {
        System.out.println("Инкапсуляция: баскетбольное табло");
        BasketballScoreboard.runExample();

        System.out.println();
        System.out.println("Наследование: игроки баскетбольной команды");
        BasketballPlayers.runExample();

        System.out.println();
        System.out.println("Полиморфизм: тактики защиты");
        BasketballDefense.runExample();

        System.out.println();
        System.out.println("Композиция и агрегация: баскетбольный матч");
        BasketballMatch.runExample();

        System.out.println();
        System.out.println("Иерархия классов: зоопарк");
        Zoo.runExample();
    }
}
