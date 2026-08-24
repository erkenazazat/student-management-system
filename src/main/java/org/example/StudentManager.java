package org.example;

import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }
    public void showAllStudents() {
        for (Student student : students) {
            System.out.println(student);
        }
    }
    public Student findStudent(int id) {
        for (Student student : students) {
            if (student.getID()==id) {
                return student;
            }
        }
        return null;
    }
    public void removeStudent(int id) {
        for (Student student : students) {
            if (student.getID()==id) {
                students.remove(student);
                break;
            }
        }
    }
    public double calculateAverageGPA() {
        double sum =0;
        for (Student student : students) {
            sum += student.getGpa();
        }
        return sum/students.size();
    }
}
