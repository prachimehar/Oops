package Oops.inheritance;

public class HybridInheritance {

    public interface A{
        void show();
    }

    public static class B{
        void display(){
            System.out.println("from B");
        }
    }

    public static class C extends B implements A{
        public void show(){
            System.out.println("from A");
        }
    }

    public static void main(String[] args) {
        C c = new C();
        c.show();
        c.display();

    }
}
