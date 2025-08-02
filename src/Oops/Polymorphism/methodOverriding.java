package Oops.Polymorphism;

public class methodOverriding {

    // Overriding happens in two classes (parent-child). one class overriding the another class methods and variable
    public static class A{
        void print(){
            System.out.println("printing from A");;
        }
    }
    public static  class B extends A{
         void print(){
             super.print(); // calls A;s print
             System.out.println("printing from B");
         }
    }

    public static void main(String[] args) {
         A a = new B(); // upcasting
         a.print();     // this will call B's print
    }
}
