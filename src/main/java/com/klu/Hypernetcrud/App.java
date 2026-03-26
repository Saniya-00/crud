package com.klu.Hypernetcrud;

import java.util.List;

import com.klu.dao.StudentDao;
import com.klu.entity.Student;

public class App {
    public static void main(String[] args) {

        try {
            StudentDao sdao = new StudentDao();

            // ---------- INSERT ----------
            Student s1 = new Student();
            s1.setName("Sandeep");
            sdao.saveStudent(s1);

            Student s2 = new Student();
            s2.setName("Parvathi");
            sdao.saveStudent(s2);

            Student s3 = new Student();
            s3.setName("Saniya");
            sdao.saveStudent(s3);

            // ---------- SELECT ALL ----------
            System.out.println("\nAll Students:");
            List<Student> li = sdao.getAllStudents();
            for (Student st : li) {
                System.out.println(st);
            }

            // ---------- SELECT BY ID ----------
            Student st1 = sdao.getById(1);
            System.out.println("\nStudent with ID 1: " + st1);

            // ---------- UPDATE ----------
            Student st2 = new Student();
            st2.setId(1);
            st2.setName("Mohana");
            sdao.updateStudent(st2);

            // ---------- DELETE ----------
            sdao.deleteStudent(2);

            // ---------- FINAL SELECT ----------
            System.out.println("\nAfter Update & Delete:");
            List<Student> li1 = sdao.getAllStudents();
            for (Student st : li1) {
                System.out.println(st);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
