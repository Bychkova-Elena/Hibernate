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

        User user1 = new User("Lena");
        User user2 = new User("Bob");

        Post post1 = new Post("Title1", user1);
        Post post2 = new Post("Title2", user1);
        Post post3 = new Post("Title3", user1);
        Post post4 = new Post("Title4", user2);

        Session session = sessionFactory.openSession();
        session.beginTransaction();
        try {
            session.persist(user1);
            session.persist(user2);
            session.persist(post1);
            session.persist(post2);
            session.persist(post3);
            session.persist(post4);
            session.getTransaction().commit();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            session.getTransaction().rollback();
        }

        session.close();

        session = sessionFactory.openSession();

        List<Post> posts = session.createQuery(
                "SELECT p FROM Post p LEFT JOIN FETCH p.user u LEFT JOIN FETCH u.profile", Post.class
        ).getResultList();

        for (Post post : posts) {
            System.out.println(post.getUser().getUsername());
        }
        session.close();
    }
}