package Oops.Abstraction;

public class exampleAbstractClass {
    public static abstract class Shape{
        String color;
        public abstract double area();
        public abstract String toString();
        public Shape(String color){
            System.out.println("shape constructor called");
            this.color = color;
        }
        String getColor(){
            return color;
        }
    }
    public static class Circle extends Shape{
        double radius ;
        public Circle(String color, double radius){
             super(color);
             System.out.println("circle constructor called");
             this.radius = radius;
        }
        public double area(){
            return Math.PI * Math.pow(radius,2);
        }
        public String toString(){
            return "color is "+ super.getColor() + " and area is "+area();
        }
    }
    public static class Rectangle extends Shape{
        int length, breadth ;
        public Rectangle(String color,int length,int breadth){
            super(color);
            System.out.println("Rectangle constructor called");
            this.length = length;
            this.breadth = breadth;
        }
        public double area(){
            return length*breadth;
        }
        public String toString(){
            return "color is "+super.color+" and area is "+ area();
        }
    }
    public static void main(String[] args) {
        Circle c = new Circle("red",4);
        Rectangle r = new Rectangle("purple",5,7);
        System.out.println(c.toString());
        System.out.println(r.toString());

    }
}
