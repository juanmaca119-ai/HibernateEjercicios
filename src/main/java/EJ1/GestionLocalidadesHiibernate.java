package EJ1;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.exception.ConstraintViolationException;

import java.util.Scanner;

public class GestionLocalidadesHiibernate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SessionFactory sf = HibernateUtil.getSessionFactory();

        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\nMenú: ");
            System.out.println("1. Añadir localidad");
            System.out.println("2. Consultar una localidad (codigo)");
            System.out.println("3. Actualizar senso");
            System.out.println("4. Eliminar una localidad");
            System.out.println("5. Mostrar todas las localidades");
            System.out.println("0. Salir");

            System.out.println("introduce una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    anadirLocalidad(sc);
                    break;

                case 2:consultarLocalidad(sc);
                    break;

                case 3:
                    //
                    break;

                case 4:
                    //
                    break;

                case 5:
                    //
                    break;

                case 0:
                    System.out.println("saliendo");
                    break;
                default:
                    System.out.println("error, elija otra opción");
                    break;
            }
        }
        sf.close();
        sc.close();
    }

    //1. añadir loclidad
    public static void anadirLocalidad (Scanner sc ) {
        SessionFactory sf = HibernateUtil.getSessionFactory();

        System.out.println("código de la localidad: ");
        int cod_loc = sc.nextInt();

        System.out.println("ingrese el nombre de la localidad");
        String nombre = sc.nextLine();

        System.out.println("ingrese el censo");
        int censo = sc.nextInt();

        System.out.println("ingrese el num de habitantes");
        int num_habitantes = sc.nextInt();

        System.out.println("ingrese el nombre de la provincia");
        String nom_provincia = sc.nextLine();

        sc.nextLine();

        Localidad localidad = new Localidad(cod_loc, nombre, censo, num_habitantes, nom_provincia);

        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        try {
            session.persist(localidad);
            tx.commit();
            System.out.println("localidad añadida correctamente");
        } catch (ConstraintViolationException e) {
            tx.rollback();
            System.out.println("Error: Inserte correctamente la localidad");
        } catch (Exception e) {
            tx.rollback();
            System.out.println("Error: " + e.getMessage());
        } finally {
            session.close();
        }
    }

    //2. consultar localidad por código
    public static void consultarLocalidad (Scanner sc) {
        SessionFactory sf = HibernateUtil   .getSessionFactory();
        Session session = sf.openSession();

        System.out.println("Introduce el id de la localidad que quieras buscar: ");
        int id = sc.nextInt();
        sc.nextLine();

        Localidad localidad = session.get (Localidad.class, id);

        if (localidad != null) {
            System.out.println(localidad);
        } else {
            System.out.println("No se encontró la localidad");
        }
        session.close();
    }



}
