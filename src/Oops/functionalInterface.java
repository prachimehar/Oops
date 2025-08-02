package Oops;

public class functionalInterface {
    //A Functional Interface is an interface that contains exactly one abstract method.
    @FunctionalInterface
    interface A{
        int operate(int n1,int n2);
       // If you accidentally add another abstract method, the compiler throws an error
    }
    public static void main(String[] args) {
        A add = (a, b) -> {
            return a + b;
        };
        A multiply = (a,b) -> {
            return a * b;
        };
        //  A multiply = (a,b) -> a*b; --- in short

        System.out.println(add.operate(4,6));
        System.out.println(multiply.operate(4,6));
    }
}
