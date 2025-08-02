package Oops.inheritance;

public class singleLevelInheritance {

        public static class Animal{
            public void eat(){
                System.out.println("this animal eats food");
            }
        }
        public static class dog extends Animal{
            public void bark(){
                System.out.println("the dog barks");
            }

        }
        public static void main(String[] args) {
            dog d = new dog();
            d.bark();
            d.eat();

        }

}
