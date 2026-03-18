package main;

import model.Student;
import model.Address;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Address address = new Address();
        address.setCity("Kolkata");
        address.setState("WB");
        address.setPincode("700001");

        Student student = new Student();
        student.setName("Test Student");
        student.setEmail("test@gmail.com");
        student.setAddress(address);

        session.save(student);

        tx.commit();
        session.close();

        System.out.println("Student Saved");
    }
}