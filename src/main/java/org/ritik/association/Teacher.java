package org.ritik.association;

import java.util.ArrayList;
import java.util.List;

public class Teacher {
    private final String name;
    private final List<Student> students = new ArrayList<>();
    public Teacher(String name){
        this.name = name;
    }

    public void addStudent(Student student){
        students.add(student);
        student.addTeacher(this);
    }

    public void printStudents(){
        System.out.println(name + " teaches : ");
        for (Student st : students){
            System.out.print(st.getName() + " ");
        }
        System.out.println();
    }

    public String getName(){
        return name;
    }

}
