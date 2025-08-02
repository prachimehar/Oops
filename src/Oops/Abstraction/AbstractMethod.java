package Oops.Abstraction;
abstract class Animals {
    private String name;
    public Animals(String name) {
        this.name = name;
    }
    abstract void makeSound();
    public void displayInfo() {
        System.out.println("Name: " + name);
    }
}
class Dog extends Animals {
    public Dog(String name) {
        super(name);
    }
    void makeSound() {
        System.out.println("Woof! Woof!");
    }
}
class Cat extends Animals {
    public Cat(String name) {
        super(name);
    }
    @Override
    void makeSound() {
        System.out.println("Meow!");
    }
}
public class AbstractMethod {
    public static void main(String[] args) {
        Cat c = new Cat("kitty");
        c.makeSound();
        c.displayInfo();
        Dog d = new Dog("misti");
        d.makeSound();
        d.displayInfo();
    }
}
