package Oops;

public class Encapsulation {
    public static class Person{
        private String name;

//        Person(String name){
//            this.name = name;
//        }

        public String getName(){
            return name;
        }
        public void setName(String name){
            this.name = name;
        }

    }
    public static void main(String[] args) {
        Person p = new Person();
        p.setName(" Prachi");
        System.out.println( p.getName());


    }
}
