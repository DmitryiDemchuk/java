package zoo.animals;

import zoo.care.Feedable;

public class Lion extends Animal implements Feedable {
    public Lion(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " рычит.");
    }

    @Override
    public void feed() {
        System.out.println(getName() + " получает мясо.");
    }
}
