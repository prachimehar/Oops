package Oops;



public class studentClass {
    public static void main(String[] args) {
        System.out.println(Student.getNumberOfStudent());
        Student s1 = new Student("prachi",34,9.9);
        System.out.println(s1.name);
        System.out.println(s1.rno);
        System.out.println(s1.percentage);
        System.out.println(s1.getNumberOfStudent());
        Student s2 = new Student("rachna",34,9.9);
        System.out.println(s2.getNumberOfStudent());
        Student s3 = new Student("harsh",34,9.9);
        System.out.println(s3.getNumberOfStudent());



    }
}
