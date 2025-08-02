package Oops.Abstraction;

public class Interface {
    public interface D{
        void display();
    }
    public interface A extends D{
        void show();
        String toString();
    }

    public static class B implements A {
        int len;

        @Override
        public void show() {
            System.out.println("Printing from A");
        }
        public void display(){
            System.out.println("display from D");
        }

        public B(int len){
            this.len = len;
        }
        public String toString(){
            return "length is "+len;
        }
    }
    public static class C implements A {
        int n1;
        int n2;
        @Override
        public void show() {
            System.out.println("Printing from B");
        }

        @Override
        public void display() {
            System.out.println("display from D");
        }

        public C(int n1, int n2){
            this.n1 = n1;
            this.n2 = n2;
        }
        public int sum(int n1,int n2){
            return n1+n2;
        }
        public String toString(){
            return "Addition of n1 and n2 is "+sum(n1,n2);
        }
    }

    public static void main(String[] args) {
        B b = new B(5);
        b.show();
        b.display();
        System.out.println(b.toString());
        C c = new C(4,6);
        c.show();
        c.display();
        System.out.println(c.toString());
    }
}