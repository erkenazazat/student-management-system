package org.example;

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Student student1 = new Student(1, "Yerkenaz", 18, 4.0);
        Student student2 = new Student(2, "Perizat", 19, 3.9);
        manager.addStudent(student1);
        manager.addStudent(student2);
        manager.showAllStudents();
        System.out.println(manager.findStudent(1));
        manager.showAllStudents();
        System.out.println(manager.calculateAverageGPA());
    }
}