package EJ1;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    // Única instancia de SessionFactory
    private static final SessionFactory sessionFactory =
            new Configuration().configure().buildSessionFactory();
    // Devuelve la SessionFactory
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
