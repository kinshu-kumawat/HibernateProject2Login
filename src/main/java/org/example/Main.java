package org.example;

import org.hibernate.Session;

public class Main {

    public static void main(String[] args) {

        HiberSession hs = new HiberSession();
        Session session = hs.getSession();

        session.beginTransaction();

        // INSERT
//        Student st = new Student();
//        st.setName("Reema");
//        st.setPhone(9876543210L);
//        st.setPassword(1234);
//        session.persist(st);

        // UPDATE
//        Student stu = session.find(Student.class, 2);
//        if (stu != null) {
//            stu.setName("Teena");
//            stu.setPhone(8943474838L);
//            stu.setPassword(7080);
//            session.merge(stu);
//            System.out.println("Updated...");
//        }

        // DELETE
//        Student stu = session.find(Student.class, 2);
//        if (stu != null) {
//            session.remove(stu);
//            System.out.println("Deleted...");
//        }

        session.getTransaction().commit();
        session.close();
    }
}