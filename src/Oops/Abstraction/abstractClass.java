package Oops.Abstraction;

public class abstractClass {
    public static abstract class A{
        abstract void show();
        void display(){
            System.out.println("from class A");
        }
    }
    public static class B extends A{
        void show(){
            System.out.println("from class B ");
        }
    }
    public static void main(String[] args) {
        B b = new B();
        b.show();
        b.display();


    }
}
