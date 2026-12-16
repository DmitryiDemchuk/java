/*
 * Польза наследования. Разыгрывающий и центровой — баскетболисты.
 * Общий класс Player хранит имя и номер и выводит данные игрока.
 * Оба подкласса используют этот код и описывают свою роль на площадке.
 * 
 *
 * Возможный вред. Если игрок может менять позицию по ходу матча,
 * подклассы привязывают позицию к типу объекта. При смене позиции
 * пришлось бы создавать новый объект и переносить данные игрока.
 */
package oop;

public class BasketballPlayers {
    private abstract static class Player {
        private final String name;
        private final int number;

        Player(String name, int number) {
            this.name = name;
            this.number = number;
        }

        abstract String describeRole();

        void printInfo() {
            System.out.printf("№%d %s — %s%n", number, name, describeRole());
        }
    }

    private static class PointGuard extends Player {
        PointGuard(String name, int number) {
            super(name, number);
        }

        @Override
        String describeRole() {
            return "разыгрывающий: ведёт мяч и организует атаки";
        }

        void shootThreePointer() {
            System.out.println("Разыгрывающий бросает из-за трёхочковой линии.");
        }
    }

    private static class Center extends Player {
        Center(String name, int number) {
            super(name, number);
        }

        @Override
        String describeRole() {
            return "центровой: играет под кольцом и борется за подборы";
        }

        void setScreen() {
            System.out.println("Центровой ставит заслон для партнёра.");
        }
    }

    static void runExample() {
        PointGuard guard = new PointGuard("Алексей", 7);
        Center center = new Center("Иван", 15);
        guard.printInfo();
        guard.shootThreePointer();
        center.printInfo();
        center.setScreen();
    }
}
