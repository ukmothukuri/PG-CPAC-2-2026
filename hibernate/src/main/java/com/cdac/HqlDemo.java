package com.cdac;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.cdac.dao.StudentDAO;
import com.cdac.entity.Student;

public class HqlDemo {

    static void run() {
        SessionFactory sf = HibernateUtil.getSessionFactory();
        StudentDAO dao = new StudentDAO();
        dao.save(new Student("Alex", "alex@mail.com"));
        dao.save(new Student("Bina", "bina@mail.com"));
        dao.save(new Student("Chitra", "chitra@mail.com"));
        dao.save(new Student("Arun", "arun@mail.com"));

        try (Session session = sf.openSession()) {

            Main.banner("HQL: filter and sort (names starting with A)");
            List<Student> a = session.createQuery(
                    "FROM Student s WHERE s.name LIKE :n ORDER BY s.name", Student.class)
                    .setParameter("n", "A%")
                    .getResultList();
            a.forEach(System.out::println);

            Main.banner("HQL: count");
            Long total = session.createQuery(
                    "SELECT COUNT(s) FROM Student s", Long.class).getSingleResult();
            System.out.println("Total students: " + total);

            Main.banner("HQL: pagination (page size 2)");
            for (int page = 0; page < 2; page++) {
                List<Student> rows = session.createQuery("FROM Student ORDER BY id", Student.class)
                        .setFirstResult(page * 2)
                        .setMaxResults(2)
                        .getResultList();
                System.out.println("Page " + (page + 1) + ": " + rows);
            }

            Main.banner("HQL: bulk update (needs a transaction)");
            Transaction tx = session.beginTransaction();
            int changed = session.createMutationQuery(
                    "UPDATE Student SET email = :e WHERE name = :n")
                    .setParameter("e", "alex@school.org")
                    .setParameter("n", "Alex")
                    .executeUpdate();
            tx.commit();
            System.out.println("Rows updated: " + changed);
        }
    }
}
