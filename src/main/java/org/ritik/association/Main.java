package org.ritik.association;

public class Main {
    public static void main(String[] args) {
        Teacher ayush = new Teacher("Ayush shukla");
        Teacher amit = new Teacher("Amit sharma");

        Student ritik = new Student("Ritik Gaur");
        Student vaishnavi = new Student("Vaishnavi Sharma");

        ayush.addStudent(ritik);
        ayush.addStudent(vaishnavi);
        amit.addStudent(ritik);

        ayush.printStudents();
        amit.printStudents();

        ritik.printTeachers();
        vaishnavi.printTeachers();


    }
}
