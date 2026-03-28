package bychkova.dev;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.springframework.context.annotation.Bean;

@org.springframework.context.annotation.Configuration
public class HibernateConfiguration {
    @Bean
    public SessionFactory sessionFactory() {
        Configuration configuration = new Configuration();
        configuration.addAnnotatedClass(Movie.class);
        configuration.addAnnotatedClass(User.class);
        configuration.addAnnotatedClass(UserProfile.class);
        configuration.addAnnotatedClass(Post.class);

        // Настройки подключения
        configuration.setProperty("hibernate.connection.driver_class", "org.postgresql.Driver");
        configuration.setProperty("hibernate.connection.url", "jdbc:postgresql://localhost:5432/postgres");
        configuration.setProperty("hibernate.connection.username", "postgres");
        configuration.setProperty("hibernate.connection.password", "root");
        configuration.setProperty("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");

        // Чтобы видеть SQL из Hibernate
        configuration.setProperty("hibernate.show_sql", "true");

        // Стратегия управления схемой: для обучения используем create-drop
        configuration.setProperty("hibernate.hbm2ddl.auto", "create-drop");

        return configuration.buildSessionFactory();
    }
}
