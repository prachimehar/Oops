package Oops;

public class Student {
    String name;
    int rno;
    double percentage;
    private static int numberOfStudent;

    public static int getNumberOfStudent(){
        return numberOfStudent;
    }
    public void setRno(int rno){
        this.rno = rno;
    }
    public Student(){
    }
    public Student(String name, int rno,double percentage){
        this.name = name;
        this.rno = rno;
        this.percentage = percentage;
        numberOfStudent++;
    }
}
