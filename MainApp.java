package com.example.hibernatecrud;

import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();

        // Create new students
        Student s1 = new Student("John Doe", "Java", 22);
        Student s2 = new Student("Alice Smith", "Python", 21);
        dao.saveStudent(s1);
        dao.saveStudent(s2);

        // Read all students
        List<Student> students = dao.getAllStudents();
        System.out.println("All Students:");
        for (Student s : students) {
            System.out.println(s);
        }

        // Update a student
        Student updateStudent = dao.getStudent(1);
        if (updateStudent != null) {
            updateStudent.setCourse("Spring Framework");
            dao.updateStudent(updateStudent);
        }

        // Delete a student
        dao.deleteStudent(2);

        System.out.println("\nAfter update and delete:");
        dao.getAllStudents().forEach(System.out::println);

        HibernateUtil.shutdown();
    }
}