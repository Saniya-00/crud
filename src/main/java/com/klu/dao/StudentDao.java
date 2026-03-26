package com.klu.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.klu.entity.Student;
import com.klu.util.StudentUtil;

public class StudentDao {

    // ---------- INSERT ----------
    public void saveStudent(Student s) {
        Session session = StudentUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(s);

        tx.commit();
        session.close();

        System.out.println("Inserted -> " + s.getName());
    }

    // ---------- SELECT ALL ----------
    public List<Student> getAllStudents() {

        Session session = StudentUtil.getSessionFactory().openSession();

        Query<Student> q =
            session.createQuery("from Student", Student.class);

        List<Student> list = q.list();

        session.close();
        return list;
    }

    // ---------- SELECT BY ID ----------
    public Student getById(int id) {

        Session session = StudentUtil.getSessionFactory().openSession();

        Student s = session.get(Student.class, id);

        session.close();
        return s;
    }

    // ---------- UPDATE ----------
    public void updateStudent(Student s) {

        Session session = StudentUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.update(s);

        tx.commit();
        session.close();

        System.out.println("Updated -> " + s.getId());
    }

    // ---------- DELETE ----------
    public void deleteStudent(int id) {

        Session session = StudentUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Student s = session.get(Student.class, id);

        if (s != null) {
            session.delete(s);
            System.out.println("Deleted -> " + id);
        } else {
            System.out.println("Record not found -> " + id);
        }

        tx.commit();
        session.close();
    }
}
