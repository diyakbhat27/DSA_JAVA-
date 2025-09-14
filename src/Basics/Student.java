package Basics;

public class Student {
    String name;
    int usn;
    static String college;

    Student(String name, int usn){
        this.name = name;
        this.usn = usn;
        college = "JIT";
    }

    void printDetails(){
        System.out.println("Student name is " + this.name);
        System.out.println("Student usn is " + this.usn);
        System.out.println("Student college name is " + college);
    }
    public static void main(String[] args){
        Student s1 = new Student("Ashank", 123);
        Student s2 = new Student("Abhishek", 345);
        s1.printDetails();
        s2.printDetails();
    }
}