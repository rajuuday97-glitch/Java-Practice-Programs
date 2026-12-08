// Abstraction
abstract class Animal {

    // Encapsulation
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    abstract void sound();
}

// Inheritance
class Dog extends Animal {

    public Dog(String name) {
        super(name);
    }

    @Override
    void sound() {
        System.out.println(getName() + " says: Bark");
    }
}

class Cat extends Animal {

    public Cat(String name) {
        super(name);
    }

    @Override
    void sound() {
        System.out.println(getName() + " says: Meow");
    }
}

public class OOPConcepts {
    public static void main(String[] args) {

        // Polymorphism
        Animal dog = new Dog("Tommy");
        Animal cat = new Cat("Kitty");

        dog.sound();
        cat.sound();
    }
}
