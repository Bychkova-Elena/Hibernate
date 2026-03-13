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

        //CREATE
        Session session = sessionFactory.openSession();

        session.beginTransaction();
        Movie movie1 = new Movie("Назад в будущее", "Комедия", 1985);
        Movie movie2 = new Movie("Криминальное чтиво", "Драма", 1994);
        Movie movie3 = new Movie("Молчание мышат", "Драма", 1991);

        session.persist(movie1);
        session.persist(movie2);
        session.persist(movie3);
        session.getTransaction().commit();

        session.close();

        //READ
        Session session2 = sessionFactory.openSession();
        List<Movie> moviesList = session2.createQuery("FROM Movie", Movie.class).list();

        System.out.println("All movie:");
        for (Movie m : moviesList) {
            System.out.println(m.toString());
        }

        List<Movie> dramasMovie = session2.createQuery(
                "select m from Movie m where m.genre = 'Драма'", Movie.class
        ).list();

        System.out.println("dramasMovie:");
        for (Movie dm : dramasMovie) {
            System.out.println(dm);
        }

        //UPDATE
        session2.beginTransaction();
        Movie updMovie = session2.get(Movie.class, 3L);
        updMovie.setTitle("Молчание ягнят");
        session2.getTransaction().commit();

        //DELETE
        session2.beginTransaction();
        Movie delMovie = session2.get(Movie.class, 1L);
        session2.delete(delMovie);
        session2.getTransaction().commit();

        //READ
        List<Movie> movies = session2.createQuery("SELECT m FROM Movie m", Movie.class).list();
        System.out.println("All movie:");
        for (Movie m : movies) {
            System.out.println(m.toString());
        }

        session2.close();
    }
}