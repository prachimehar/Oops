package Oops;

public class fractionClass {

    public static Fraction add(Fraction f1, Fraction f2){

        int numerator = f1.num*f2.den + f2.num*f1.den;
        int denominator = f1.den*f2.den;
        Fraction f3 = new Fraction(numerator,denominator);
        return f3;

    }
    public static Fraction substract(Fraction f1,Fraction f2){
        int numerator = f1.num*f2.den - f2.num*f1.den;
        int denominator = f1.den*f2.den;
        Fraction f4 = new Fraction(numerator,denominator);
        return f4;
    }
    public static Fraction multiply(Fraction f1,Fraction f2){
        int num = f1.num*f2.num;
        int deno = f1.den*f2.den;
        Fraction f5 = new Fraction(num,deno);
        return f5;
    }
    public static Fraction divide(Fraction f1,Fraction f2){
        int num = f1.num*f2.den;
        int deno = f1.den*f2.num;
        Fraction f6 = new Fraction(num,deno);
        return f6;
    }
    public static int gcd(int num, int den){

        int min = Math.min(num,den);
        for (int i = min; i >=1 ; i--) {
            if(num%i == 0 && den%i == 0) {
                return i;
            }
        }
        return min;

    }
    public static class Fraction{
        int num;
        int den;

        Fraction(int num, int den){
            this.num = num;
            this.den = den;
            simplify();
        }

        public void simplify() {
            int hcf = gcd(num,den);
            num /= hcf;
            den /= hcf;
        }
    }
    public static void main(String[] args) {

        Fraction f1 = new Fraction(7,21);
        System.out.println(f1.num + "/"+f1.den);

        Fraction f2 = new Fraction(1,6);
        System.out.println(f2.num + "/"+f2.den);

        Fraction f3 = add(f1,f2);
        System.out.println("Addition: "+ f3.num + "/"+f3.den);

        Fraction f4 = substract(f1,f2);
        System.out.println("Substraction: "+f4.num + "/"+f4.den);

        Fraction f5 = multiply(f1,f2);
        System.out.println("Multiply: "+f5.num + "/"+f5.den);

        Fraction f6 = divide(f1,f2);
        System.out.println("divide "+f6.num + "/"+f6.den);





    }
}
