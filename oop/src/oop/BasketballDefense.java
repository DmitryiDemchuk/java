/*
 * Польза полиморфизма. Команда вызывает defend() через интерфейс Defense.
 * При личной защите игроки опекают соперников, при зонной — закрывают зоны.
 * Какой метод выполнится, зависит от выбранной тренером тактики.
 * Новую тактику можно добавить без изменения вызова defend().
 *
 * Возможный вред. Эти классы симулируют действия матча, но сложная логика упразднена
 * чтобы не потерять суть задания - показать полиморфизм. Если бы классы действительно
 * отличались лишь одной строкой, то полиморфизм был бы лишним, а обойтись
 * можно было бы только енумом в единственном классе.
 */
package oop;

public class BasketballDefense {

    //приватный интерфейс так как вне это класса он не нужен.
    private interface Defense {
        void defend();
    }

    private static class ManToManDefense implements Defense {
        @Override
        public void defend() {
            System.out.println("Личная защита - каждый игрок опекает своего соперника.");
        }
    }

    private static class ZoneDefense implements Defense {
        @Override
        public void defend() {
            System.out.println("Зонная защита - каждый игрок отвечает за свой участок площадки.");
        }
    }

    static void runExample() {
        Defense defense = new ManToManDefense();
        defense.defend();

        System.out.println("После тайм-аута тренер меняет тактику.");
        defense = new ZoneDefense();
        defense.defend();
    }
}
