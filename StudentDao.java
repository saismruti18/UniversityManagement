package dao;

import model.Student;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

import java.util.List;

public class StudentDao {

    public void saveStudent(Student student){

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(student);

        tx.commit();
        session.close();
    }

    public List<Student> getAllStudents(){

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Student> list = session.createQuery("from Student",Student.class).list();

        session.close();

        return list;
    }

    public Student getStudentById(int id){

        Session session = HibernateUtil.getSessionFactory().openSession();

        Student s = session.get(Student.class,id);

        session.close();

        return s;
    }

    public void updateStudent(Student student){

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.update(student);

        tx.commit();
        session.close();
    }

    public void deleteStudent(int id){

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Student s = session.get(Student.class,id);

        session.delete(s);

        tx.commit();
        session.close();
    }

}
