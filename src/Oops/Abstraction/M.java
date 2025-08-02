package Oops.Abstraction;
abstract class Animal {
    private String name;
    public Animal(String name){
        this.name = name;
        System.out.println("Animal named " + name + " is created.");
    }
    abstract void move();
    public void eat() {
        System.out.println(name + " is eating.");
    }
    public final void makeSound() {
        System.out.println(name + " makes a sound.");
    }
}
class Lion extends Animal {
    public Lion(String name) {
        super(name); // constructor of the abstract class
    }
    void move() {
        System.out.println("The lion is running.");
    }
}
public class M {
    public static void main(String[] args) {
        Lion l = new Lion("simba");
        l.eat();
        l.makeSound();
        l.move();
    }
}
