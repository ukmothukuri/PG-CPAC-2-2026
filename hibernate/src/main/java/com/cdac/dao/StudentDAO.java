package com.cdac.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.cdac.HibernateUtil;
import com.cdac.entity.Student;

public class StudentDAO {

    private final SessionFactory sf = HibernateUtil.getSessionFactory();

    public void save(Student s) {
        Transaction tx = null;
        try (Session session = sf.openSession()) {
            tx = session.beginTransaction();
            session.persist(s);
            tx.commit();
        } catch (RuntimeException e) {
            if (tx != null) tx.rollback();   // undo on failure
            throw e;
        }
    }

    public Student findById(int id) {
        try (Session session = sf.openSession()) {
            return session.get(Student.class, id);
        }
    }

    public List<Student> findAll() {
        try (Session session = sf.openSession()) {
            return session.createQuery("FROM Student ORDER BY id", Student.class)
                          .getResultList();
        }
    }

    public void update(Student s) {
        try (Session session = sf.openSession()) {
            Transaction tx = session.beginTransaction();
            session.merge(s);      // reattaches a detached object
            tx.commit();
        }
    }

    public void delete(int id) {
        try (Session session = sf.openSession()) {
            Transaction tx = session.beginTransaction();
            Student s = session.get(Student.class, id);
            if (s != null) session.remove(s);
            tx.commit();
        }
    }
}
