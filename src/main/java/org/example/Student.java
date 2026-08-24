package org.example;

public class Student {
    private int ID;
    private String name;
    private int age;
    private double gpa;

    public Student(int ID, String name, int age, double gpa) {
        this.ID=ID;
        this.name=name;
        this.age=age;
        this.gpa=gpa;
    }
    public int getID() { return ID; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public double getGpa() { return gpa; }

    public void setID(int ID) { this.ID=ID; }
    public void setName(String name) { this.name=name; }
    public void setAge(int age) { this.age=age; }
    public void setGpa(double gpa) { this.gpa=gpa; }

    @Override
    public String toString() {
        return "Student{name='"+name+"', age="+age+", gpa="+gpa+"}";
    }
}
