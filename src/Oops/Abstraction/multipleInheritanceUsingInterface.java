package Oops.Abstraction;

public class multipleInheritanceUsingInterface {

    interface A{
        int add(int n1,int n2);
    }

    interface B{
        int multiply(int n1,int n2);
    }

    interface C extends A,B{
        int divide(int n1,int n2);
    }


    public static class D implements C{

        public int add(int n1,int n2){
            return n1+n2;
        }
        public int multiply(int n1,int n2){
            return n1*n2;
        }
        public int divide(int n1,int n2){
            return n1/n2;
        }
    }
    public static void main(String[] args) {
        D d = new D();
        System.out.println("Add: " + d.add(10, 5));
        System.out.println("Multiply: " + d.multiply(10, 5));
        System.out.println("Divide: " + d.divide(10, 5));
    }

}
