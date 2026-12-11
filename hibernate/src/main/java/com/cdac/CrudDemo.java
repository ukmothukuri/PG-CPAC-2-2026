package com.cdac;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.cdac.dao.StudentDAO;
import com.cdac.entity.Student;

public class CrudDemo {

    static void run() {
        StudentDAO dao = new StudentDAO();

        Main.banner("CREATE: save two students");
        Student asha = new Student("Asha", "asha@mail.com");   // transient
        Student ravi = new Student("Ravi", "ravi@mail.com");
        dao.save(asha);                                         // now has an id
        dao.save(ravi);
        
        dao.findAll().forEach(System.out::println);

        Main.banner("READ: find by id");
        System.out.println(dao.findById(asha.getId()));

        Main.banner("UPDATE (1): dirty checking inside one Session");
        SessionFactory sf = HibernateUtil.getSessionFactory();
        try (Session session = sf.openSession()) {
            Transaction tx = session.beginTransaction();
            Student s = session.get(Student.class, asha.getId());  // persistent
            s.setEmail("asha@new.com");                            // no save call needed
            tx.commit();                                           // UPDATE runs here
        }
        System.out.println(dao.findById(asha.getId()));

        Main.banner("UPDATE (2): detached object plus merge");
        Student detached = dao.findById(ravi.getId());   // Session already closed
        detached.setName("Ravi Kumar");                  // change is not tracked yet
        dao.update(detached);                            // merge saves it
        System.out.println(dao.findById(ravi.getId()));

        Main.banner("DELETE");
        dao.delete(ravi.getId());
        dao.findAll().forEach(System.out::println);
    }
}
