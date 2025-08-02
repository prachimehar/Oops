package Oops;

public class isPrimeByFunctionalInterface {
    @FunctionalInterface
    interface Prime{
        boolean isPrime(int n);
    }
    public static void main(String[] args) {
        Prime checkPrime=(num)->{
            if (num < 2) return false;
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) return false;
            }
            return true;
        };
        System.out.println("Is 7 prime? " + checkPrime.isPrime(7));  // true
        System.out.println("Is 10 prime? " +  checkPrime.isPrime(10));
    }
}
