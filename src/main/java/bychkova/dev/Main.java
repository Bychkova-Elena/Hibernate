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

        User user = new User("Lena");
        UserProfile profile = new UserProfile(21, user);

        Session session = sessionFactory.openSession();
        session.beginTransaction();
        try {
            session.persist(user);
            session.persist(profile);
            session.getTransaction().commit();

            System.out.println("Profile data: username:" + profile);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            session.getTransaction().rollback();
        }

        session.close();

        session = sessionFactory.openSession();
        User userById = session.get(User.class, 1L);
        System.out.println("Users profile: " + userById.getProfile());
        session.close();

        session = sessionFactory.openSession();
        session.beginTransaction();

        try {
            session.remove(profile);
            session.remove(user);
            session.getTransaction().commit();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            session.getTransaction().rollback();
        }
        session.close();
    }
}