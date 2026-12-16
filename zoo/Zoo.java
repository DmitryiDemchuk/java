/*
 * Animal хранит общие данные животных и объявляет метод для их звуков.
 * Lion, Penguin и Tiger задают поведение конкретных видов.
 * Интерфейс Feedable реализуют только животные, которых игрок может кормить.
 */
package zoo;

import java.util.ArrayList;
import java.util.List;
import zoo.animals.Animal;
import zoo.animals.Lion;
import zoo.animals.Penguin;
import zoo.animals.Tiger;
import zoo.care.Feedable;

public class Zoo {
    private final List<Animal> animals = new ArrayList<>();

    public void addAnimal(Animal animal) {
        animals.add(animal);
    }

    public void listenToAnimals() {
        for (Animal animal : animals) {
            animal.makeSound();
        }
    }

    public void feedAnimals() {
        for (Animal animal : animals) {
            if (animal instanceof Feedable feedable) {
                feedable.feed();
            } else {
                System.out.println("Игрок не может кормить это животное (" + animal.getName() + ").");
            }
        }
    }

    //запуск в мейне
    public static void runExample() {
        Zoo zoo = new Zoo();
        zoo.addAnimal(new Lion("Лев"));
        zoo.addAnimal(new Penguin("Пингвин"));
        zoo.addAnimal(new Tiger("Тигр"));

        System.out.println("Звуки обитателей:");
        zoo.listenToAnimals();
        System.out.println("Время кормления:");
        zoo.feedAnimals();
    }
}
