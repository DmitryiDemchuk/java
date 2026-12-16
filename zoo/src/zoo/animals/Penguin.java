package zoo.animals;

import zoo.care.Feedable;

public class Penguin extends Animal implements Feedable {
    public Penguin(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " зовёт других пингвинов.");
    }

    @Override
    public void feed() {
        System.out.println(getName() + " получает рыбу.");
    }
}
