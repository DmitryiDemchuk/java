package zoo.animals;


//невозможность кормить только для демонстрации
public class Tiger extends Animal {
    public Tiger(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " рычит.");
    }
}
