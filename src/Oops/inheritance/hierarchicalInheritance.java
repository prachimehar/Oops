package Oops.inheritance;

public class hierarchicalInheritance {
    public static class A{
        public void eats(){
            System.out.println("eating");
        }
    }
    public static class B extends A{
        public void dance(){
            System.out.println("dancing");
        }
    }
    public static class C extends A{
        public void plays(){
            System.out.println("playing");
        }
    }
    public static void main(String[] args) {
        B b = new B();
        b.dance();
        b.eats();

        C c = new C();
        c.plays();
        c.eats();
    }
}
