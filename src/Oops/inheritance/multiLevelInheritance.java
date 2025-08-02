package Oops.inheritance;

public class multiLevelInheritance {
    public static class A{
        public void eats(){
            System.out.println("i eats");
        }
    }
    public static class B extends A{
        public void dance(){
            System.out.println("i dance");
        }
    }
    public static class C extends B{
        public void playMusic(){
            System.out.println("i play music");
        }
    }
    public static void main(String[] args) {
        C c = new C();
        c.eats();
        c.dance();
        c.playMusic();
    }
}
