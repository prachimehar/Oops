package Oops.inheritance;

public class multipleInheritanceUsingInterfaces {
    public interface A {
        void show();
    }
    public interface B {
        void display();
    }
    public static class C implements A, B{

        public void show() {
            System.out.println("from A");
        }

        public void display() {
            System.out.println("from B");
        }
    }
    public static void main(String[] args) {
        C c = new C();
        c.show();
        c.display();

    }
}
