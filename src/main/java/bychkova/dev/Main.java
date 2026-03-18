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

        Movie movie = new Movie("Назад в будущее", "Комедия", 1985);
        System.out.println("Объект в состоянии transient");

        Session session = sessionFactory.openSession();
        session.beginTransaction();
        session.persist(movie);
        System.out.println("Объект в состоянии persist");
        session.getTransaction().commit();
        session.close();
        System.out.println("Объект в состоянии detached");

        movie.setTitle("Назад в будущее 2");

        session = sessionFactory.openSession();
        session.beginTransaction();
        session.merge(movie);
        System.out.println("Объект в состоянии persist");
        session.getTransaction().commit();
        session.close();
        System.out.println("Объект в состоянии detached");

        session = sessionFactory.openSession();
        session.beginTransaction();
        session.remove(movie);
        System.out.println("Объект в состоянии removed");
        session.getTransaction().commit();
        session.close();
    }
}