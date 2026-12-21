
import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class PruebaHibernate {
    public static void main(String[] args) {

        // Obtiene la SessionFactory
        SessionFactory sessionFactory =
                HibernateUtil.getSessionFactory();

        // Comprueba que Hibernate reconoce Producto
        sessionFactory.getMetamodel().entity(Producto.class);
        System.out.println("Entidad Producto reconocida correctamente.");

        // Abre una sesión con la base de datos
        Session session = sessionFactory.openSession();
        System.out.println("Conexión establecida correctamente.");

        // Cierra la sesión
        session.close();

        // Libera la SessionFactory
        sessionFactory.close();
    }
}
