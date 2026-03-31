package bychkova.dev;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("bychkova.dev");

        SessionFactory sessionFactory = context.getBean(SessionFactory.class);

        Student student1 = new Student("Lena");
        Student student2 = new Student("Misha");
        Student student3 = new Student("Sveta");

        Course course1 = new Course("math-1");
        Course course2 = new Course("math-2");

        Session session = sessionFactory.openSession();
        session.beginTransaction();
        session.save(student1);
        session.save(student2);
        session.save(student3);
        session.save(course1);
        session.save(course2);

        student1.addCourse(course1);
        student1.addCourse(course2);
        student2.addCourse(course1);

        session.getTransaction().commit();
        session.close();
    }
}