package Oops.Polymorphism;

public class methodOverloading {
    // Method Overloading same name method but different parameter
    public static class Addition{
        int add(int n,int m){
            return n + m;
        }
        int add(int n, int m, int k){
            return n + m + k;
        }
        double add(double n,double m){
            return n + m;
        }
    }
    public static void main(String[] args) {
        Addition sum = new Addition();
        System.out.println(sum.add(5,7));
        System.out.println( sum.add(6,8,9));
        System.out.println( sum.add(6.9,7.8));
    }
}
