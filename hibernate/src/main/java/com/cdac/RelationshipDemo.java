package com.cdac;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.cdac.entity.Course;
import com.cdac.entity.Department;
import com.cdac.entity.Student;
import com.cdac.entity.StudentCard;

public class RelationshipDemo {

    static void run()
    {
        SessionFactory sf = HibernateUtil.getSessionFactory();

        Main.banner("One-to-many: Department with Students (cascade)");
        int deptId;
        try (Session session = sf.openSession()) {
            Transaction tx = session.beginTransaction();
            Department cs = new Department("Computer Science");
            cs.addStudent(new Student("Meera", "meera@mail.com"));
            cs.addStudent(new Student("Nikhil", "nikhil@mail.com"));
            session.persist(cs);            // cascade also saves both students
            tx.commit();
            deptId = cs.getId();
        }
        try (Session session = sf.openSession()) {
            Department found = session.get(Department.class, deptId);
            System.out.println(found + " has " + found.getStudents().size() + " students");
            found.getStudents().forEach(System.out::println);
        }

        Main.banner("One-to-one: Student and StudentCard");
        try (Session session = sf.openSession()) {
            Transaction tx = session.beginTransaction();
            Student karan = new Student("Karan", "karan@mail.com");
            karan.setCard(new StudentCard("C-1001"));
            session.persist(karan);         // cascade also saves the card
            tx.commit();
            Student loaded = session.get(Student.class, karan.getId());
            System.out.println(loaded + " -> " + loaded.getCard());
        }

        Main.banner("Many-to-many: Student and Course");
        try (Session session = sf.openSession()) {
            Transaction tx = session.beginTransaction();
            Course java = new Course("Java", 4);
            Course hibernate = new Course("Hibernate", 3);
            session.persist(java);
            session.persist(hibernate);

            Student priya = new Student("Priya", "priya@mail.com");
            priya.getCourses().add(java);
            priya.getCourses().add(hibernate);
            session.persist(priya);

            Student om = new Student("Om", "om@mail.com");
            om.getCourses().add(java);
            session.persist(om);
            tx.commit();

            List<Student> javaStudents = session.createQuery(
                    "SELECT s FROM Student s JOIN s.courses c WHERE c.title = :t ORDER BY s.name",
                    Student.class)
                    .setParameter("t", "Java")
                    .getResultList();
            System.out.println("Students enrolled in Java: " + javaStudents);
        }
    }
}
