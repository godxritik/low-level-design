package org.ritik.association;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private final String name;
    private final List<Teacher> teachers = new ArrayList<>();

    public Student(String name) {
        this.name = name;
    }

    public void addTeacher(Teacher teacher){
        teachers.add(teacher);
    }

    public void printTeachers(){
        System.out.println(name + " studies from : ");
        for (Teacher t : teachers){
            System.out.print(t.getName() + " ");
        }
        System.out.println();
    }

    public String getName(){
        return name;
    }
}
