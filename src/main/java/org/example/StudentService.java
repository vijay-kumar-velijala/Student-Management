package org.example;

import java.util.ArrayList;

public class StudentService {

    private ArrayList<Student> students =new ArrayList<>();

    public void addStudent(Student student){
        students.add(student);
        System.out.println("Student added Successfully");

    }
}
