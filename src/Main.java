import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void stringSplitting(String s){
        String[] parts = s.replaceAll("[^a-zA-Z]", " ").split("\\s+");
        if(parts.length == 1 && parts[0].equals("")){
            System.out.println(0);
            return;
        }
        System.out.println(parts.length);
        for (String part : parts) {
            System.out.println(part);
        }
    }
    public static void main(String[] args) {

        int n=4;
            System.out.println(n/0);
        System.out.println("dfghnjm");
    }
}